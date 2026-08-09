package com.samuel.gestion_ecole.Controller;

import com.samuel.gestion_ecole.Service.ServiceProfesseur;
import com.samuel.gestion_ecole.Model.ModelProfesseur;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/professeur")
public class ControllerProfesseur{

    @Autowired
    private ServiceProfesseur service;
    
    @GetMapping
    public List<ModelProfesseur> all(){return service.getAll();}

    @GetMapping("/{id}")
    public ResponseEntity<ModelProfesseur> one(@PathVariable Long id){
        return service.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<ModelProfesseur> garder(@RequestBody ModelProfesseur put){
        ModelProfesseur bh=service.create(put);
        return ResponseEntity.ok(bh);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelProfesseur> changer(@PathVariable Long id, @RequestBody ModelProfesseur gf){
        ModelProfesseur qs=service.update(id, gf);
        return ResponseEntity.ok(qs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ModelProfesseur> effacer(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}