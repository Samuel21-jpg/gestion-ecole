package com.samuel.gestion_ecole.Service;

import com.samuel.gestion_ecole.Repository.RepositoryProfesseur;
import com.samuel.gestion_ecole.Model.ModelProfesseur;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ServiceProfesseur{

    @Autowired
    private RepositoryProfesseur repos;

    public List<ModelProfesseur> getAll(){return repos.findAll();}
    public Optional<ModelProfesseur> getById(Long id){return repos.findById(id);}
    public ModelProfesseur create(ModelProfesseur un){return repos.save(un);}
    public ModelProfesseur update(Long id, ModelProfesseur deux){deux.setId(id); return repos.save(deux);}
    public void delete(Long id){ repos.deleteById(id);}
}