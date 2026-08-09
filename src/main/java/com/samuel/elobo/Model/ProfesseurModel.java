package com.samuel.elobo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="professeur")
public class ProfesseurModel{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String specialite;

     public ProfesseurModel(){}

    public ProfesseurModel(String nom, String prenom, String specialite){
        this.nom=nom;
        this.prenom=prenom;
        this.specialite=specialite;
    }

    public String getNom(){return this.nom;}
    public String getPrenom(){return this.prenom;}
    public String getMatricule(){return this.specialite;}
    public Long getId(){return this.id;}

    public void setNom(String name){this.nom=name;}
    public void setPrenom(String surname){this.prenom=surname;}
    public void setSpecialite(String mat){this.specialite=mat;}
    public void setId(Long od){this.id=od;}

}