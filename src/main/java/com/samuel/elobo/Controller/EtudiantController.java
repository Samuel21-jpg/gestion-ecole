package com.samuel.elobo.Controller;

import com.samuel.elobo.Model.EtudiantModel;
import com.samuel.elobo.Service.EtudiantService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/etudiant")
public class EtudiantController{

    @Autowired
    private EtudiantService etudiant;

    @GetMapping
    public List<EtudiantModel> All(){return etudiant.getAll();}

    @GetMapping("/{id}")
    public ResponseEntity<EtudiantModel> one(@PathVariable Long id){return etudiant.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<EtudiantModel> sav(@RequestBody EtudiantModel et){
        EtudiantModel gf= etudiant.create(et);
        return ResponseEntity.ok(gf);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EtudiantModel> change(@PathVariable Long id,@RequestBody EtudiantModel nouv){
        EtudiantModel fr= etudiant.update(id, nouv);
        return ResponseEntity.ok(fr);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EtudiantModel> effacer(@PathVariable Long id){
        etudiant.delete(id);
        return ResponseEntity.noContent().build();
    }

}