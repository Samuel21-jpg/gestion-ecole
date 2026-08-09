package com.samuel.elobo.Service;

import com.samuel.elobo.Repository.ProfesseurRepository;
import com.samuel.elobo.Model.ProfesseurModel;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class ProfesseurService{

    private ProfesseurRepository repos;

    public List<ProfesseurModel> getAll(){return repos.findAll();}
    public Optional<ProfesseurModel> getById(Long id){return repos.findById(id);}
    public ProfesseurModel create(ProfesseurModel cours){return repos.save(cours);}
    public ProfesseurModel update(Long id, ProfesseurModel cours){cours.setId(id);
        return repos.save(cours);
    }
    public void delete(Long id){repos.deleteById(id);}
}