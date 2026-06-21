package com.srilakshmi.placementtracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.srilakshmi.placementtracker.model.Company;

@Service
public class CompanyService {

    private List<Company> companies = new ArrayList<>();

    private int idCounter = 1;

    public List<Company> getCompanies() {
        return companies;
    }

    

public String addCompany(Company company) {

    company.setId(idCounter++);
    companies.add(company);

    return "Company Added Successfully";
}

    public String updateCompany(int id, Company updatedCompany) {

        for (Company company : companies) {

            if (company.getId() == id) {

                company.setCompanyName(updatedCompany.getCompanyName());
                company.setStatus(updatedCompany.getStatus());

                return "Company Updated Successfully";
            }
        }

        return "Company Not Found";
    }

    public String deleteCompany(int id) {

        for (Company company : companies) {

          if (company.getId().equals(id)) {

                companies.remove(company);

                return "Company Deleted Successfully";
            }
        }

        return "Company Not Found";
    }
}