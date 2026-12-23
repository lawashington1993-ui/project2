package com.medilabo.risk.service;

import com.medilabo.risk.model.PatientNote;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;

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
        assertEquals("In Danger", riskService.calculateLevel(3, 29, "M"));
        assertEquals("In Danger", riskService.calculateLevel(4, 20, "Male"));
    }

    @Test
    void shouldReturnInDangerForUnderThirtyFemaleWithFourTerms() {
        assertEquals("In Danger", riskService.calculateLevel(4, 28, "F"));
        assertEquals("In Danger", riskService.calculateLevel(5, 25, "Female"));
    }

    @Test
    void shouldReturnEarlyOnsetForUnderThirtyMaleWithFiveTerms() {
        assertEquals("Early Onset", riskService.calculateLevel(5, 29, "M"));
    }

    @Test
    void shouldReturnEarlyOnsetForUnderThirtyFemaleWithSixTerms() {
        assertEquals("Early Onset", riskService.calculateLevel(6, 29, "F"));
    }

    @Test
    void shouldReturnEarlyOnsetForOverThirtyPatientWithEightTerms() {
        assertEquals("Early Onset", riskService.calculateLevel(8, 31, "F"));
    }

    @Test
    void shouldCountEachTriggerTermOnlyOnceAndIgnoreCase() {
        PatientNote note = new PatientNote();
        note.setNote("Hemoglobin A1C and microalbumin; smoking, abnormal findings, and dizziness.");

        assertEquals(5, riskService.countTriggerTerms(new PatientNote[]{note}));
    }
}
