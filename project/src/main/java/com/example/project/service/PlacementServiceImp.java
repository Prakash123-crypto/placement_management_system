package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.PlacementDetails;
import com.example.project.repository.PlacementRepository;

@Service
public class PlacementServiceImp implements PlacementService 
{
    @Autowired
    private PlacementRepository Repo;

    public List<PlacementDetails> getAllDetails()
    {
        return Repo.findAll(); // "select * from placementdetails"
    }

    public void saveStudentDetails(PlacementDetails details)
    {
        Repo.save(details); // insert into 
    }

    public void deleteStudent(int id)
    {
        Repo.deleteById(id);
    }

    public void updateStudent(int id,PlacementDetails detail)
    {
        PlacementDetails pd = Repo.findById(id).get();
        pd.setStud_name(detail.getStud_name());
        pd.setReg_no(detail.getReg_no());
        pd.setMailid(detail.getMailid());
        pd.setMobilenumber(detail.getMobilenumber());
        pd.setCompanyname(detail.getCompanyname());
        pd.setCtc(detail.getCtc());
        Repo.save(pd);
    }

    public PlacementDetails getDetailsById(int id)
    {
        return Repo.findById(id).get();
    }
}
