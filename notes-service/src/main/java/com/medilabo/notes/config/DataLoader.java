package com.medilabo.notes.config;

import com.medilabo.notes.model.PatientNote;
import com.medilabo.notes.repository.PatientNoteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    // Loads one representative note set for each test patient only when MongoDB is empty.
    @Bean
    CommandLineRunner loadNotes(PatientNoteRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(note(1L, "No abnormal findings."));
                repository.save(note(2L, "Patient reports weight gain and smoking. Height and cholesterol measured."));
                repository.save(note(3L, "Microalbumin abnormal. Hemoglobin A1C elevated; patient also reports dizziness and relapse."));
                repository.save(note(4L, "Hemoglobin A1C, microalbumin, height, weight, smoking, abnormal, cholesterol, dizziness, relapse, reaction and antibody are documented."));
            }
        };
    }

    private PatientNote note(Long patientId, String text) {
        PatientNote note = new PatientNote();
        note.setPatientId(patientId);
        note.setNote(text);
        return note;
    }
}
