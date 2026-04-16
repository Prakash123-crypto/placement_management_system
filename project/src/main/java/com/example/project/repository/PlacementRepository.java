package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.model.PlacementDetails;

public interface PlacementRepository extends JpaRepository<PlacementDetails,Integer>{
    
}
