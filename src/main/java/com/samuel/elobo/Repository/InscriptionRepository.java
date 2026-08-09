package com.samuel.elobo.Repository;

import com.samuel.elobo.Model.InscriptionModel;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface InscriptionRepository extends JpaRepository<InscriptionModel,Long>{}