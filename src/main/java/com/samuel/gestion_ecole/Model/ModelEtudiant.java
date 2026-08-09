package com.samuel.gestion_ecole.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="etudiants")
public class ModelEtudiant{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Champ Obligatoire !")
    private String nom;

    @NotBlank(message="Champ Obligatoire !")
    private String prenom;

    @NotBlank(message="Champ Obligatoire !")
    private String matricule;

    @NotNull(message="L'âge est obligatoire")
    @Positive(message="L'âge doit être positif")
    private Integer age;

    @OneToMany(mappedBy="etudiant")
    private List<ModelInscription> scoll;
}