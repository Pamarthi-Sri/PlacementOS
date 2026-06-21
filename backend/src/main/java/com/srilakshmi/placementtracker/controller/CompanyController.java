package com.srilakshmi.placementtracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srilakshmi.placementtracker.model.Company;
import com.srilakshmi.placementtracker.service.CompanyService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/companies")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @GetMapping
    public List<Company> getCompanies(){
        return companyService.getCompanies();
    }
    @PostMapping
    public String addCompany(@RequestBody Company company){
        return companyService.addCompany(company);
    }
    @PutMapping("/{id}")
    public String updateCompany(@PathVariable int id,@RequestBody Company company){
        return companyService.updateCompany(id, company);
    }
    @DeleteMapping("/{id}")
    public String deleteCompany(@PathVariable int id){
        return companyService.deleteCompany(id);
    }
}
