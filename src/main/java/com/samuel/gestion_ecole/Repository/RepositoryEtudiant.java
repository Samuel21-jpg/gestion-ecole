package com.samuel.gestion_ecole.Repository;

import com.samuel.gestion_ecole.Model.ModelEtudiant;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RepositoryEtudiant extends JpaRepository<ModelEtudiant,Long>{}