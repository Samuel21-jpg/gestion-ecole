package com.samuel.elobo.Repository;

import com.samuel.elobo.Model.CoursModel;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CoursRepository extends JpaRepository<CoursModel,Long>{}