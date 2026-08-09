package com.samuel.elobo.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.*;

@Data
@Entity
@Table(name="cours")
public class CoursModel{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

   
    private String professeur;

   private int duree;

    private String intitule;

    @OneToMany(mappedBy="cours")
    private List<InscriptionModel> liste= new ArrayList<>();

    public CoursModel(){}

    public CoursModel(String intitule, int duree, String professeur){
        this.intitule=intitule;
        this.duree=duree;
        this.professeur=professeur;
    }
    public String getIntitule(){return this.intitule;}
    public Long getId(){return this.id;}
    public int getDuree(){return this.duree;}
    public String getProfesseur(){return this.professeur;}

    public void setId(Long sd){this.id=sd;}
    public void setIntitule(String nom){this.intitule=nom;}
    public void setDuree(int temp){this.duree=temp;}
    public void setProfesseur(String name){this.professeur=name;}
}