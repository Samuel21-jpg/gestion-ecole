package com.samuel.gestion_ecole.Service;

import com.samuel.gestion_ecole.Repository.RepositoryInscription;
import com.samuel.gestion_ecole.Model.ModelInscription;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ServiceInscription{

    @Autowired
    private RepositoryInscription repos;

    public List<ModelInscription> getAll(){return repos.findAll();}
    public Optional<ModelInscription> getById(Long id){return repos.findById(id);}
    public ModelInscription create(ModelInscription un){return repos.save(un);}
    public ModelInscription update(Long id, ModelInscription deux){deux.setId(id); return repos.save(deux);}
    public void delete(Long id){ repos.deleteById(id);}
}