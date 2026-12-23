package com.medilabo.patient.controller;

import com.medilabo.patient.model.Patient;
import com.medilabo.patient.repository.PatientRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PatientControllerTest {
    @Test
    void shouldFindPatientById() {
        PatientRepository repository = mock(PatientRepository.class);
        Patient patient = patient();
        when(repository.findById(1L)).thenReturn(Optional.of(patient));

        var response = new PatientController(repository).get(1L);

        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals(patient, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenPatientDoesNotExist() {
        PatientRepository repository = mock(PatientRepository.class);
        when(repository.findById(99L)).thenReturn(Optional.empty());

        var response = new PatientController(repository).get(99L);

        assertTrue(response.getStatusCode().is4xxClientError());
    }

    @Test
    void shouldCreatePatient() {
        PatientRepository repository = mock(PatientRepository.class);
        Patient patient = patient();
        when(repository.save(patient)).thenReturn(patient);

        var response = new PatientController(repository).create(patient);

        assertEquals(201, response.getStatusCode().value());
        verify(repository).save(patient);
    }

    private Patient patient() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFamilyName("Test");
        patient.setGivenName("Patient");
        patient.setDateOfBirth(LocalDate.of(1990, 1, 1));
        patient.setSex("F");
        return patient;
    }
}
