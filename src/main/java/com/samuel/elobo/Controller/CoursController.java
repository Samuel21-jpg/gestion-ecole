package com.samuel.elobo.Controller;

import com.samuel.elobo.Model.CoursModel;
import com.samuel.elobo.Service.CoursService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/cours")
public class CoursController{

@Autowired
private CoursService service;

@GetMapping
public List<CoursModel> all(){return service.getAll();}

@GetMapping("/{id}")
public ResponseEntity<CoursModel> one(@PathVariable Long id){
    return service.getById(id)
    .map(ResponseEntity::ok)
    .orElse(ResponseEntity.notFound().build());
}

@PostMapping("/save")
public ResponseEntity<CoursModel> garder(@RequestBody CoursModel cours){
    CoursModel fd=service.create(cours);
    return ResponseEntity.ok(fd);
}

@PutMapping("/{id}")
public ResponseEntity<CoursModel> updat(@PathVariable Long id, @RequestBody CoursModel model){
    CoursModel hg= service.update(id, model);
    return ResponseEntity.ok(hg);
}

@DeleteMapping("/{id}")
public ResponseEntity<CoursModel> effacer(@PathVariable Long id){
    service.delete(id);
    return ResponseEntity.noContent().build();
}
}