package com.medilabo.notes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Document(collection = "patient_notes")
public class PatientNote {
    // MongoDB stores each physician note as a flexible document; no SQL join or fixed note length is required.
    @Id
    private String id;
    @NotNull
    private Long patientId;
    @NotBlank
    private String note;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
