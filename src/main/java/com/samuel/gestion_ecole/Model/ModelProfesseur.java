package com.samuel.gestion_ecole.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="professeurs")
public class ModelProfesseur{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Champ Obligatoire !")
    private String nom;

    @NotBlank(message="Champ Obligatoire !")
    private String prenom;

    @NotBlank(message="Champ Obligatoire !")
    private String specialite;

    @OneToOne
    @JoinColumn(name="prof_cours")
    private ModelCours enseigne;
}