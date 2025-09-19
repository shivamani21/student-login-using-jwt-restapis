package com.manitech.studentlogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.manitech.studentlogin.entity.Subject;
import com.manitech.studentlogin.entity.User;
import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findByStudent(User student);
}
