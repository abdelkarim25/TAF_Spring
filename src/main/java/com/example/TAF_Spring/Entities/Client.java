package com.example.TAF_Spring.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Size(min = 4, message = "Le nom doit contenir au moins 4 caracteres")
    private String nom;
    @Size(min = 4, message = "Le prenom doit contenir au moins 4 caracteres")
    private String prenom;
    //@NotNull(message = "L'age est obligatoire")
    @Min(value = 18, message = "L'age doit etre superieur ou egal a 18")
    private int age;
}
