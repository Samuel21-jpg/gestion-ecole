package com.samuel.elobo.Service;

import com.samuel.elobo.Repository.EtudiantRepository;
import com.samuel.elobo.Model.EtudiantModel;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class EtudiantService{

    @Autowired
    private EtudiantRepository etudiant;

    public List<EtudiantModel> getAll(){return etudiant.findAll();}
    public Optional<EtudiantModel> getById(Long id){return etudiant.findById(id);}
    public EtudiantModel create(EtudiantModel eleve){return etudiant.save(eleve);}
    public EtudiantModel update(Long id, EtudiantModel eleve){eleve.setId(id);
        return etudiant.save(eleve);
    }
    public void delete(Long id){etudiant.deleteById(id);}
}