package com.manitech.studentlogin.service;

import com.manitech.studentlogin.entity.Subject;
import com.manitech.studentlogin.entity.User;
import com.manitech.studentlogin.repository.SubjectRepository;
import com.manitech.studentlogin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    public Subject addSubject(String email, Subject subject) {
        User student = userRepository.findByEmail(email).orElseThrow();
        subject.setStudent(student);
        return subjectRepository.save(subject);
    }

    public List<Subject> getSubjects(String email) {
        User student = userRepository.findByEmail(email).orElseThrow();
        return subjectRepository.findByStudent(student);
    }

    public Subject updateSubject(Long id, Subject newSubject) {
        Subject subject = subjectRepository.findById(id).orElseThrow();
        subject.setSubjectName(newSubject.getSubjectName());
        subject.setDescription(newSubject.getDescription());
        return subjectRepository.save(subject);
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}
