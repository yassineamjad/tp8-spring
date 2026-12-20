package edu.mlia.students;

import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
class StudentMapper {
    StudentResponse response(Student student) {
        return new StudentResponse(student.id, student.firstName, student.lastName, student.email,
                student.major, student.enrollmentYear);
    }

    void update(Student student, StudentRequest request) {
        student.firstName = request.firstName().strip();
        student.lastName = request.lastName().strip();
        student.email = request.email().strip().toLowerCase(Locale.ROOT);
        student.major = request.major().strip();
        student.enrollmentYear = request.enrollmentYear();
    }
}
