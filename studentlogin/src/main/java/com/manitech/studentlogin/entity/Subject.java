package com.manitech.studentlogin.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "subjects")
@Data
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectName;
    private String description;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;
}
