package com.srilakshmi.placementtracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    @Autowired
    private CompanyService companyService;

    @Autowired
    private SkillService skillService;
     
    public String getDashboard(){
        return "Total Companies: "
                + companyService.getCompanies().size()
                + " | Total Skills: "
                + skillService.getSkills().size();
    }
    
}
