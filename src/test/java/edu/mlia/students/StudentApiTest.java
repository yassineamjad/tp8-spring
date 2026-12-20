package edu.mlia.students;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability
class StudentApiTest {
    @Autowired MockMvc mvc;

    @Test
    void verifiesCrudStatsErrorsAndMetrics() throws Exception {
        String student = """
                {"firstName":"Salma","lastName":"Aziz","email":"salma@example.test","major":"IA","enrollmentYear":2026}
                """;
        String location = mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(student))
                .andExpect(status().isCreated()).andReturn().getResponse().getHeader("Location");
        mvc.perform(get(location)).andExpect(status().isOk()).andExpect(jsonPath("$.firstName").value("Salma"));
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(student))
                .andExpect(status().isConflict());
        mvc.perform(put(location).contentType(MediaType.APPLICATION_JSON).content(student.replace("IA","Java")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.major").value("Java"));
        mvc.perform(get("/api/students/stats/by-year")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].year").value(2026)).andExpect(jsonPath("$[0].count").value(1));
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.firstName").exists());
        mvc.perform(delete(location)).andExpect(status().isNoContent());
        mvc.perform(get(location)).andExpect(status().isNotFound());
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
                .andExpect(content().string(containsString("/api/students")));
        mvc.perform(get("/actuator/health/readiness")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
        mvc.perform(get("/actuator/prometheus")).andExpect(status().isOk())
                .andExpect(content().string(containsString("jvm_memory_used_bytes")));
    }
}
