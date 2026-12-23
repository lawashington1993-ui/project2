package com.medilabo.risk.model;

public class RiskReport {
    // DTO returned to the frontend and gateway; it contains the result but not sensitive patient fields.
    private Long patientId;
    private String familyName;
    private String givenName;
    private int triggerTermCount;
    private String riskLevel;

    public RiskReport() {}

    public RiskReport(Long patientId, String familyName, String givenName, int triggerTermCount, String riskLevel) {
        this.patientId = patientId;
        this.familyName = familyName;
        this.givenName = givenName;
        this.triggerTermCount = triggerTermCount;
        this.riskLevel = riskLevel;
    }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getFamilyName() { return familyName; }
    public void setFamilyName(String familyName) { this.familyName = familyName; }
    public String getGivenName() { return givenName; }
    public void setGivenName(String givenName) { this.givenName = givenName; }
    public int getTriggerTermCount() { return triggerTermCount; }
    public void setTriggerTermCount(int triggerTermCount) { this.triggerTermCount = triggerTermCount; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
}
