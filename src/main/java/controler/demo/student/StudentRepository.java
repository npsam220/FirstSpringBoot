package controler.demo.student;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByStudentNameContainingIgnoreCase(String keyword, Pageable pageable);
    Page<Student> findByClassName(String className, Pageable pageable);
}
