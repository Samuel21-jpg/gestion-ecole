package com.samuel.gestion_ecole.Service;

import com.samuel.gestion_ecole.Repository.RepositoryCours;
import com.samuel.gestion_ecole.Model.ModelCours;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ServiceCours{

    @Autowired
    private RepositoryCours repos;

    public List<ModelCours> getAll(){return repos.findAll();}
    public Optional<ModelCours> getById(Long id){return repos.findById(id);}
    public ModelCours create(ModelCours un){return repos.save(un);}
    public ModelCours update(Long id, ModelCours deux){deux.setId(id); return repos.save(deux);}
    public void delete(Long id){ repos.deleteById(id);}
}