package com.example.studentmanagement.enitity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;

    private Integer score;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonBackReference

    private Student student;
}