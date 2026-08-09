package com.samuel.gestion_ecole.Repository;

import com.samuel.gestion_ecole.Model.ModelInscription;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryInscription extends JpaRepository<ModelInscription,Long>{}