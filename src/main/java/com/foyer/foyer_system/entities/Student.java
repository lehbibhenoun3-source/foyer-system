package com.foyer.foyer_system.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Entity
@Getter @Setter @ToString
@NoArgsConstructor @AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "le nom est obligatoire")
    private String firstName;

    @NotBlank(message = "le nom de famille est obligatoire")
    private String lastName;

    @NotBlank(message = "tu doit ecrire un email!")
    private String email;

    @NotBlank
    @Size(min = 4, max = 8)
    private String cin;
    private java.time.LocalDate dateOfBirth;
}
