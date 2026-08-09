package com.samuel.gestion_ecole.Controller;

import com.samuel.gestion_ecole.Service.ServiceCours;
import com.samuel.gestion_ecole.Model.ModelCours;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/cours")
public class ControllerCours{

    @Autowired
    private ServiceCours service;
    
    @GetMapping
    public List<ModelCours> all(){return service.getAll();}

    @GetMapping("/{id}")
    public ResponseEntity<ModelCours> one(@PathVariable Long id){
        return service.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<ModelCours> garder(@RequestBody ModelCours put){
        ModelCours bh=service.create(put);
        return ResponseEntity.ok(bh);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelCours> changer(@PathVariable Long id, @RequestBody ModelCours gf){
        ModelCours qs=service.update(id, gf);
        return ResponseEntity.ok(qs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ModelCours> effacer(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}