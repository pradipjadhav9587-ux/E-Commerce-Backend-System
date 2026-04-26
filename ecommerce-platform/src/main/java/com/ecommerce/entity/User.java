package com.ecommerce.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    //UNIQUE + NOT NULL
    @Column(unique = true, nullable = false)
    private String email;

    //WRITE ONLY PASSWORD
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    //ROLE FOR SECURITY
    @Column(nullable = false)
    private String role = "USER";
}