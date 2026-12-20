package edu.mlia.students;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("""
            select new edu.mlia.students.YearCount(s.enrollmentYear, count(s))
            from Student s group by s.enrollmentYear order by s.enrollmentYear
            """)
    List<YearCount> byYear();
}
