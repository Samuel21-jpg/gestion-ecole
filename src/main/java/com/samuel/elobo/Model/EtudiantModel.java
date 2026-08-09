package com.samuel.elobo.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.*;

@Data
@Entity
@Table(name="etudiants")
public class EtudiantModel{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String nom;
 
    private String prenom;

    private String matricule;

    private int age;

    @OneToMany(mappedBy="inscrire")
    private List<InscriptionModel> liste= new ArrayList<>();

    public EtudiantModel(){}

    public EtudiantModel(String nom, String prenom, String matricule, int age){
        this.nom=nom;
        this.prenom=prenom;
        this.matricule=matricule;
        this.age=age;
    }

    public String getNom(){return this.nom;}
    public String getPrenom(){return this.prenom;}
    public String getMatricule(){return this.matricule;}
    public int getAge(){return this.age;}
    public Long getId(){return this.id;}

    public void setNom(String name){this.nom=name;}
    public void setPrenom(String surname){this.prenom=surname;}
    public void setMatricule(String mat){this.matricule=mat;}
    public void setAge(int ag){this.age=ag;}
    public void setId(Long od){this.id=od;}
}