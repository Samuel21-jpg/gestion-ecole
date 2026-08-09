package com.samuel.elobo.Model;

import java.lang.annotation.Target;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="inscriptions")
public class InscriptionModel{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name="inscription_etudiant", nullable=false)
    private EtudiantModel inscrire;

    @ManyToOne
    @JoinColumn(name="inscription_cours", nullable=false)
    private CoursModel cours;

    public InscriptionModel(){}

    public Long getId(){return this.id;}
}