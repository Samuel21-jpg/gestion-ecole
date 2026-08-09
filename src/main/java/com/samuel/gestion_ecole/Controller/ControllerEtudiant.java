package com.samuel.gestion_ecole.Controller;

import com.samuel.gestion_ecole.Service.ServiceEtudiant;
import com.samuel.gestion_ecole.Model.ModelEtudiant;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/etudiant")
public class ControllerEtudiant{

    @Autowired
    private ServiceEtudiant service;
    
    @GetMapping()
    public List<ModelEtudiant> all(){return service.getAll();}

    @GetMapping("/{id}")
    public ResponseEntity<ModelEtudiant> one(@PathVariable Long id){
        return service.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<ModelEtudiant> garder(@RequestBody ModelEtudiant put){
        ModelEtudiant bh=service.create(put);
        return ResponseEntity.ok(bh);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelEtudiant> changer(@PathVariable Long id, @RequestBody ModelEtudiant gf){
        ModelEtudiant qs=service.update(id, gf);
        return ResponseEntity.ok(qs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ModelEtudiant> effacer(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}