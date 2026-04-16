package com.example.project.service;

import java.util.List;

import com.example.project.model.PlacementDetails;

public interface PlacementService 
{
    List<PlacementDetails> getAllDetails();
    void saveStudentDetails(PlacementDetails details); 
    void deleteStudent(int id);
    void updateStudent(int id,PlacementDetails details);
    PlacementDetails getDetailsById(int id);
}
