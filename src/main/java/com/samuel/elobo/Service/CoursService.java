package com.samuel.elobo.Service;

import com.samuel.elobo.Repository.CoursRepository;
import com.samuel.elobo.Model.CoursModel;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class CoursService{

    @Autowired
    private CoursRepository repos;

    public List<CoursModel> getAll(){return repos.findAll();}
    public Optional<CoursModel> getById(Long id){return repos.findById(id);}
    public CoursModel create(CoursModel cours){return repos.save(cours);}
    public CoursModel update(Long id, CoursModel cours){
        cours.setId(id);
        return repos.save(cours);
    }
    public void delete(Long id){repos.deleteById(id);}
}