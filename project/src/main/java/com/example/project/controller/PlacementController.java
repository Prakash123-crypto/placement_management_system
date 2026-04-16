package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.project.model.PlacementDetails;
import com.example.project.service.PlacementService;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PlacementController 
{
    @Autowired
    private PlacementService sv;

    // all are related to RESTAPI 
    @GetMapping("/placements") // if you are getting values from the DB
    public String viewHomePage(Model model)
    {
        List<PlacementDetails> details = sv.getAllDetails();
        model.addAttribute("details", details);
        return "index";
    }

    @GetMapping("/placements/addStudent")
    public String addStudent(Model model) 
    {
        PlacementDetails pd = new PlacementDetails();
        model.addAttribute("adddetails", pd);
        return "addStudent";
    }

    @PostMapping("/placements/savestudent")
    public String saveStudent(@ModelAttribute("adddetails") PlacementDetails details) 
    {
        sv.saveStudentDetails(details);
        return "redirect:/placements";
    }
    
    @GetMapping("/placements/deletestudent/{id}")
    public String deleteStudent(@PathVariable(value="id") int id)
    {
        sv.deleteStudent(id);
        return "redirect:/placements";
    }
    
    @GetMapping("/placements/updatestudent/{id}")
    public String updateStudent(@PathVariable(value="id") int id,Model model) 
    {
        PlacementDetails pd = sv.getDetailsById(id);
        model.addAttribute("detail", pd);
        return "editStudent";
    }
    
    @PostMapping("/placements/updateStudentById/{id}")
    public String updateStudentById(@PathVariable(value = "id") int id,@ModelAttribute("detail") PlacementDetails detail)
    {
        sv.updateStudent(id,detail);
        return "redirect:/placements";
    }


}
