package com.samuel.elobo.Repository;

import com.samuel.elobo.Model.EtudiantModel;
import  org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository extends JpaRepository<EtudiantModel,Long>{}