package com.medilabo.frontend.model;

public class PatientNote {
    private Long patientId;
    private String note;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
