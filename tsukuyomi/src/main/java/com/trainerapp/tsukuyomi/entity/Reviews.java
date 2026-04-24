package com.trainerapp.tsukuyomi.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name="trainer_id", nullable=false)
    private Users trainer;


    @ManyToOne
    @JoinColumn(name="student_id", nullable=false)
    private Users student;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;


    @Column(length = 1000)
    private String comment;


    private LocalDateTime createdAt;


    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
    }

}