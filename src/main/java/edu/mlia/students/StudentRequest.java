package edu.mlia.students;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.*;

public record StudentRequest(
        @JsonAlias("prenom") @NotBlank @Size(max = 100) String firstName,
        @JsonAlias("nom") @NotBlank @Size(max = 100) String lastName,
        @Email @NotBlank @Size(max = 254) String email,
        @NotBlank @Size(max = 100) String major,
        @JsonAlias("annee") @Min(1900) @Max(2100) int enrollmentYear) {}
