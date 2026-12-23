package com.medilabo.risk.service;

import com.medilabo.risk.model.PatientNote;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;

import java.time.LocalDate;
import java.time.Period;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RiskServiceTest {
    private RiskService riskService;

    @BeforeEach
    void setUp() {
        riskService = new RiskService(
                new RestTemplateBuilder(),
                "http://localhost:8081",
                "http://localhost:8082",
                "physician",
                "password");
    }

    @Test
    void shouldReturnNoneWhenNoTriggerTermsExist() {
        assertEquals("None", riskService.calculateLevel(0, 25, "M"));
    }

    @Test
    void shouldReturnBorderlineForOverThirtyPatientWithTwoToFiveTerms() {
        assertEquals("Borderline", riskService.calculateLevel(2, 31, "F"));
        assertEquals("Borderline", riskService.calculateLevel(5, 40, "M"));
    }

    @Test
    void shouldReturnInDangerForUnderThirtyMaleWithThreeTerms() {
        assertEquals("InDanger", riskService.calculateLevel(3, 29, "M"));
        assertEquals("InDanger", riskService.calculateLevel(4, 20, "Male"));
    }

    @Test
    void shouldReturnInDangerForUnderThirtyFemaleWithFourTerms() {
        assertEquals("InDanger", riskService.calculateLevel(4, 28, "F"));
        assertEquals("InDanger", riskService.calculateLevel(5, 25, "Female"));
    }

    @Test
    void shouldReturnEarlyOnsetForUnderThirtyMaleWithFiveTerms() {
        assertEquals("EarlyOnset", riskService.calculateLevel(5, 29, "M"));
    }

    @Test
    void shouldReturnEarlyOnsetForUnderThirtyFemaleWithSixTerms() {
        assertEquals("EarlyOnset", riskService.calculateLevel(6, 29, "F"));
    }

    @Test
    void shouldReturnEarlyOnsetForOverThirtyPatientWithEightTerms() {
        assertEquals("EarlyOnset", riskService.calculateLevel(8, 31, "F"));
    }

    @Test
    void shouldCountEachTriggerTermOnlyOnceAndIgnoreCase() {
        PatientNote note = new PatientNote();
        note.setNote("Hemoglobin A1C and microalbumin; smoking, abnormal findings, and dizziness.");

        assertEquals(5, riskService.countTriggerTerms(new PatientNote[]{note}));
    }

    @Test
    void shouldMatchTheOfficialSprintThreeCasesUsingSprintTwoNotes() {
        PatientNote[] patient1 = {
                note("The patient states that they \"feel very well.\" Weight is equal to or below what is recommended.")
        };
        PatientNote[] patient2 = {
                note("The patient states that they feel a lot of stress at work. They also complain that their hearing has been abnormal lately."),
                note("The patient states that they had a reaction to medication in the past three months. They also note that their hearing continues to be abnormal.")
        };
        PatientNote[] patient3 = {
                note("The patient states that they have recently started smoking."),
                note("The patient states that they used to smoke but that they quit smoking last year. They also complain of abnormal sleep apnea episodes. Laboratory tests indicate a high LDL cholesterol level.")
        };
        PatientNote[] patient4 = {
                note("The patient states that it has become difficult for them to climb stairs. They also complain of shortness of breath. Laboratory tests indicate elevated antibody levels. Reaction to medication."),
                note("The patient states that they experience back pain when sitting for long periods."),
                note("The patient states that they have recently started smoking. Hemoglobin A1C is above the recommended level."),
                note("Height, Weight, Cholesterol, Dizziness, and Reaction to medication.")
        };

        assertOfficialRisk(patient1, LocalDate.of(1966, 12, 31), "F", 1, "None");
        assertOfficialRisk(patient2, LocalDate.of(1945, 6, 24), "M", 2, "Borderline");
        assertOfficialRisk(patient3, LocalDate.of(2004, 6, 18), "M", 3, "InDanger");
        assertOfficialRisk(patient4, LocalDate.of(2002, 6, 28), "F", 8, "EarlyOnset");
    }

    private void assertOfficialRisk(PatientNote[] notes, LocalDate dateOfBirth, String sex,
                                    int expectedCount, String expectedRisk) {
        int count = riskService.countTriggerTerms(notes);
        int age = Period.between(dateOfBirth, LocalDate.now()).getYears();

        assertEquals(expectedCount, count);
        assertEquals(expectedRisk, riskService.calculateLevel(count, age, sex));
    }

    private PatientNote note(String text) {
        PatientNote note = new PatientNote();
        note.setNote(text);
        return note;
    }
}
