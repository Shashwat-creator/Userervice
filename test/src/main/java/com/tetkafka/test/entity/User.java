package com.tetkafka.test.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")  // avoid naming it `user` (reserved keyword in some DBs)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String role;
}