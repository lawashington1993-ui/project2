package com.medilabo.notes.config;

import com.medilabo.notes.model.PatientNote;
import com.medilabo.notes.repository.PatientNoteRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {
    private static final List<Long> TEST_PATIENT_IDS = List.of(1L, 2L, 3L, 4L);

    // Loads the official test notes into an empty database or replaces only test-patient notes on explicit request.
    @Bean
    CommandLineRunner loadNotes(PatientNoteRepository repository, ApplicationArguments arguments) {
        return args -> {
            if (arguments.containsOption("seed-official-test-data")) {
                repository.deleteAll(repository.findByPatientIdIn(TEST_PATIENT_IDS));
                repository.saveAll(officialTestNotes());
                return;
            }
            if (repository.count() == 0) {
                repository.saveAll(officialTestNotes());
            }
        };
    }

    private List<PatientNote> officialTestNotes() {
        return List.of(
                note(1L, "The patient states that they \"feel very well.\" Weight is equal to or below what is recommended."),
                note(2L, "The patient states that they feel a lot of stress at work. They also complain that their hearing has been abnormal lately."),
                note(2L, "The patient states that they had a reaction to medication in the past three months. They also note that their hearing continues to be abnormal."),
                note(3L, "The patient states that they have recently started smoking."),
                note(3L, "The patient states that they used to smoke but that they quit smoking last year. They also complain of abnormal sleep apnea episodes. Laboratory tests indicate a high LDL cholesterol level."),
                note(4L, "The patient states that it has become difficult for them to climb stairs. They also complain of shortness of breath. Laboratory tests indicate elevated antibody levels. Reaction to medication."),
                note(4L, "The patient states that they experience back pain when sitting for long periods."),
                note(4L, "The patient states that they have recently started smoking. Hemoglobin A1C is above the recommended level."),
                note(4L, "Height, Weight, Cholesterol, Dizziness, and Reaction to medication.")
        );
    }

    private PatientNote note(Long patientId, String text) {
        PatientNote note = new PatientNote();
        note.setPatientId(patientId);
        note.setNote(text);
        return note;
    }
}
