package com.samuel.gestion_ecole.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="cours")
public class ModelCours{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Champ Obligatoire !")
    private String intitule;


    @NotBlank(message="Champ Obligatoire !")
    @Positive(message="Une durée est positive")
    private Integer duree;

    @NotBlank(message="Champ Obligatoire !")
    private String professeur;


    @OneToMany(mappedBy="inscrire")
    private List<ModelInscription> course;

    @OneToOne(mappedBy="enseigne")
    private ModelProfesseur def;
}
