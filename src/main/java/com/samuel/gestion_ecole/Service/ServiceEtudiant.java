package com.samuel.gestion_ecole.Service;

import com.samuel.gestion_ecole.Repository.RepositoryEtudiant;
import com.samuel.gestion_ecole.Model.ModelEtudiant;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ServiceEtudiant{

    @Autowired
    private RepositoryEtudiant repos;

    public List<ModelEtudiant> getAll(){return repos.findAll();}
    public Optional<ModelEtudiant> getById(Long id){return repos.findById(id);}
    public ModelEtudiant create(ModelEtudiant un){return repos.save(un);}
    public ModelEtudiant update(Long id, ModelEtudiant deux){deux.setId(id); return repos.save(deux);}
    public void delete(Long id){ repos.deleteById(id);}
}