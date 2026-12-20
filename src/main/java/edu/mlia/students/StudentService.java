package edu.mlia.students;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
class StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository repository;
    private final StudentMapper mapper;

    StudentService(StudentRepository repository, StudentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    List<StudentResponse> all() {
        return repository.findAll(Sort.by("id")).stream().map(mapper::response).toList();
    }

    StudentResponse get(long id) { return mapper.response(require(id)); }

    @Transactional
    StudentResponse create(StudentRequest request) {
        var student = new Student();
        mapper.update(student, request);
        var response = mapper.response(repository.saveAndFlush(student));
        log.info("Étudiant créé : {}", response.id());
        return response;
    }

    @Transactional
    StudentResponse update(long id, StudentRequest request) {
        var student = require(id);
        mapper.update(student, request);
        repository.flush();
        log.info("Étudiant modifié : {}", id);
        return mapper.response(student);
    }

    @Transactional
    void delete(long id) {
        repository.delete(require(id));
        log.info("Étudiant supprimé : {}", id);
    }

    List<YearCount> stats() { return repository.byYear(); }

    private Student require(long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFound(id));
    }
}
