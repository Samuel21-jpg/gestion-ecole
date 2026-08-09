package com.samuel.gestion_ecole.Repository;

import com.samuel.gestion_ecole.Model.ModelCours;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RepositoryCours extends JpaRepository<ModelCours,Long>{}