package com.samuel.gestion_ecole.Model;

import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="inscriptions")
public class ModelInscription{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="inscrit_etudiant", nullable=false)
    private ModelEtudiant etudiant;

    @ManyToOne
    @JoinColumn(name="inscrit_cours", nullable=false)
    private ModelCours inscrire;
}