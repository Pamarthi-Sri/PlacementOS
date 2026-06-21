package com.srilakshmi.placementtracker.model;

public class Company {
    private Integer id;
    private String companyName;
    private String status;
    public Company() {
    }
    public Company(Integer id, String companyName, String status) {
        this.id = id;
        this.companyName = companyName;
        this.status = status;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    

    
}
 