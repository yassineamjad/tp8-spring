package edu.mlia.students;

class StudentNotFound extends RuntimeException {
    StudentNotFound(long id) {
        super("Étudiant introuvable : " + id);
    }
}
