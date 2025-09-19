package com.manitech.studentlogin.controller;

import com.manitech.studentlogin.entity.Subject;
import com.manitech.studentlogin.service.SubjectService;
import com.manitech.studentlogin.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    private SubjectService subjectService;

    @Autowired
    private JwtUtil jwtUtil;

    private String extractEmailFromHeader(String header) {
        return jwtUtil.extractUsername(header.substring(7));
    }

    @PostMapping
    public Subject addSubject(@RequestHeader("Authorization") String token,
                              @RequestBody Subject subject) {
        String email = extractEmailFromHeader(token);
        return subjectService.addSubject(email, subject);
    }

    @GetMapping
    public List<Subject> getSubjects(@RequestHeader("Authorization") String token) {
        String email = extractEmailFromHeader(token);
        return subjectService.getSubjects(email);
    }

    @PutMapping("/{id}")
    public Subject updateSubject(@PathVariable Long id, @RequestBody Subject subject) {
        return subjectService.updateSubject(id, subject);
    }

    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return "Subject deleted";
    }
}
