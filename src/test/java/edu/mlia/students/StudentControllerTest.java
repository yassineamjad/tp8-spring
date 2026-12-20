package edu.mlia.students;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentControllerTest {
    @Test
    void createsResourceAtItsLocation() {
        var service = mock(StudentService.class);
        var request = new StudentRequest("Salma", "Aziz", "salma@example.test", "IA", 2026);
        var student = new StudentResponse(7L, "Salma", "Aziz", "salma@example.test", "IA", 2026);
        when(service.create(request)).thenReturn(student);
        var result = new StudentController(service).create(request);
        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals("/api/students/7", result.getHeaders().getLocation().getPath());
        assertEquals(student, result.getBody());
    }
}
