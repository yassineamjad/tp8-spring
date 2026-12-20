package edu.mlia.students;

import jakarta.persistence.*;

@Entity
@Table(name = "students", uniqueConstraints = @UniqueConstraint(name = "uk_student_email", columnNames = "email"))
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, length = 100)
    String firstName;
    @Column(nullable = false, length = 100)
    String lastName;
    @Column(nullable = false, length = 254)
    String email;
    @Column(nullable = false, length = 100)
    String major;
    @Column(nullable = false)
    int enrollmentYear;

    protected Student() {}
}
