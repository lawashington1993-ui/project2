package com.medilabo.risk.model;

import java.time.LocalDate;

public class PatientData {
    private Long id;
    private String familyName;
    private String givenName;
    private LocalDate dateOfBirth;
    private String sex;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFamilyName() { return familyName; }
    public void setFamilyName(String familyName) { this.familyName = familyName; }
    public String getGivenName() { return givenName; }
    public void setGivenName(String givenName) { this.givenName = givenName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }
}
