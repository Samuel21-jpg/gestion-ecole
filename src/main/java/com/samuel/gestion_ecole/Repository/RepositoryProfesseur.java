package com.samuel.gestion_ecole.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.samuel.gestion_ecole.Model.ModelProfesseur;

@Repository
public interface RepositoryProfesseur extends JpaRepository<ModelProfesseur,Long>{}