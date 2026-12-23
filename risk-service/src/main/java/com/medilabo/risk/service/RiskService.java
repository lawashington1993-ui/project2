package com.medilabo.risk.service;

import com.medilabo.risk.model.PatientData;
import com.medilabo.risk.model.PatientNote;
import com.medilabo.risk.model.RiskReport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class RiskService {
    // Counts trigger terms once, then applies the age and gender rules from the requirements.
    private static final List<String> TRIGGERS = Arrays.asList(
            "Hemoglobin A1C", "Microalbumin", "Height", "Weight", "Smoking",
            "Abnormal", "Cholesterol", "Dizziness", "Relapse", "Reaction", "Antibody"
    );

    private final RestTemplate restTemplate;
    private final String patientUrl;
    private final String notesUrl;

    public RiskService(RestTemplateBuilder builder,
                       @Value("${risk.patient-url:http://localhost:8081}") String patientUrl,
                       @Value("${risk.notes-url:http://localhost:8082}") String notesUrl,
                       @Value("${risk.service-user:physician}") String user,
                       @Value("${risk.service-password:password}") String password) {
        this.patientUrl = patientUrl;
        this.notesUrl = notesUrl;
        this.restTemplate = builder.basicAuthentication(user, password).build();
    }

    public RiskReport assess(Long patientId) {
        PatientData patient;
        try {
            patient = restTemplate.getForObject(patientUrl + "/patient/" + patientId, PatientData.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new PatientNotFoundException(patientId);
        }
        if (patient == null) {
            throw new PatientNotFoundException(patientId);
        }

        ResponseEntity<PatientNote[]> response =
                restTemplate.exchange(notesUrl + "/patHistory/" + patientId, HttpMethod.GET,
                        HttpEntity.EMPTY, PatientNote[].class);
        PatientNote[] notes = response.getBody();
        int count = countTriggerTerms(notes == null ? new PatientNote[0] : notes);
        int age = Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears();
        String sex = patient.getSex() == null ? "" : patient.getSex().trim().toUpperCase();
        String level = calculateLevel(count, age, sex);
        return new RiskReport(patientId, patient.getFamilyName(), patient.getGivenName(), count, level);
    }

    int countTriggerTerms(PatientNote[] notes) {
        String text = Arrays.stream(notes)
                .map(PatientNote::getNote)
                .filter(value -> value != null)
                .collect(Collectors.joining("\n"))
                .toLowerCase(Locale.ROOT);
        int count = 0;
        for (String trigger : TRIGGERS) {
            if (text.contains(trigger.toLowerCase(Locale.ROOT))) {
                count++;
            }
        }
        return count;
    }

    String calculateLevel(int count, int age, String sex) {
        if (age > 30) {
            if (count >= 8) return "EarlyOnset";
            if (count >= 6) return "InDanger";
            if (count >= 2) return "Borderline";
            return "None";
        }

        boolean male = sex.startsWith("M");
        if (male) {
            if (count >= 5) return "EarlyOnset";
            if (count >= 3) return "InDanger";
            return "None";
        } else {
            if (count >= 6) return "EarlyOnset";
            if (count >= 4) return "InDanger";
            return "None";
        }
    }

    public static class PatientNotFoundException extends RuntimeException {
        public PatientNotFoundException(Long id) {
            super("Patient not found: " + id);
        }
    }
}
