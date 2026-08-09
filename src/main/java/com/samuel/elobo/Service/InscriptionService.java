package com.samuel.elobo.Service;

import com.samuel.elobo.Repository.InscriptionRepository;
import com.samuel.elobo.Model.InscriptionModel;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class InscriptionService{

    private InscriptionRepository repos;

    public List<InscriptionModel> getAll(){return repos.findAll();}
    public Optional<InscriptionModel> getById(Long id){return repos.findById(id);}
    public InscriptionModel create(InscriptionModel cours){return repos.save(cours);}
    public InscriptionModel update(Long id, InscriptionModel cours){cours.setId(id);
        return repos.save(cours);
    }
    public void delete(Long id){repos.deleteById(id);}
}