package com.trainerapp.tsukuyomi.entity;


import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Name is required")
    @Size(min=3,max=50)
    private String username;

    @NotBlank(message="Email is required")
    @Email(message="Invalid email format")
    @Column(unique=true,nullable=false)
    private String email;

    @NotBlank(message="Phone is required")
    @Pattern(
            regexp="^[0-9]{10}$",
            message="Phone must be 10 digits"
    )
    private String phone;

    @NotBlank(message="Password required")
    @Size(min=8,message="Password must be at least 8 chars")
    private String password;

   @NotNull
    @Enumerated(EnumType.STRING)
    private Role role;


    private LocalDateTime createdAt;


    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
    }

}
