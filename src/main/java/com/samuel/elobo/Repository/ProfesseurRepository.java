package com.samuel.elobo.Repository;

import com.samuel.elobo.Model.ProfesseurModel;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ProfesseurRepository extends JpaRepository<ProfesseurModel,Long>{}