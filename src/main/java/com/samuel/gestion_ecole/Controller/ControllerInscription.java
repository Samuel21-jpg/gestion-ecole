package com.samuel.gestion_ecole.Controller;

import com.samuel.gestion_ecole.Service.ServiceInscription;
import com.samuel.gestion_ecole.Model.ModelInscription;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/inscription")
public class ControllerInscription{

    @Autowired
    private ServiceInscription inscri;
    
    @GetMapping
    public List<ModelInscription> all(){return inscri.getAll();}

    @GetMapping("/{id}")
    public ResponseEntity<ModelInscription> one(@PathVariable Long id){
        return inscri.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<ModelInscription> garder(@RequestBody ModelInscription pi){
        ModelInscription bn=inscri.create(pi);
        return ResponseEntity.ok(bn);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelInscription> changer(@PathVariable Long id, @RequestBody ModelInscription gd){
        ModelInscription qs=inscri.update(id, gd);
        return ResponseEntity.ok(qs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ModelInscription> effacer(@PathVariable Long id){
        inscri.delete(id);
        return ResponseEntity.noContent().build();
    }
}