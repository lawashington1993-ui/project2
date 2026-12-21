package com.medilabo.frontend.model;

public class RiskReport {
    private Long patientId;
    private int triggerTermCount;
    private String riskLevel;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public int getTriggerTermCount() { return triggerTermCount; }
    public void setTriggerTermCount(int triggerTermCount) { this.triggerTermCount = triggerTermCount; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
}
