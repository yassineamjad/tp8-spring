package edu.mlia.students;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HelloController {
    private final String message;

    HelloController(@Value("${APP_MESSAGE:Bonjour depuis Spring Boot}") String message) {
        this.message = message;
    }

    @GetMapping("/api/hello")
    Map<String, String> hello() {
        return Map.of("message", message);
    }
}
