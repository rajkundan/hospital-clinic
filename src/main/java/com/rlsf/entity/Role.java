package com.rlsf.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false, length = 50)
    private RoleName name;

    @Column(length = 255)
    private String description;

    public enum RoleName {
        ROLE_ADMIN,
        ROLE_DOCTOR,
        ROLE_RECEPTION,
        ROLE_PHARMACIST,
        ROLE_LAB_TECHNICIAN,
        ROLE_NURSE
    }
}
