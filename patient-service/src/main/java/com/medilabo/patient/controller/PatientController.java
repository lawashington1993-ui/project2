package com.medilabo.patient.controller;

import com.medilabo.patient.model.Patient;
import com.medilabo.patient.repository.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {
    // This controller exposes patient CRUD operations; it does not contain database SQL itself.
    private final PatientRepository repository;

    public PatientController(PatientRepository repository) {
        this.repository = repository;
    }

    @GetMapping({"/patients", "/patient"})
    public List<Patient> list() {
        return repository.findAll();
    }

    @GetMapping({"/patients/{id}", "/patient/{id}"})
    public ResponseEntity<Patient> get(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping({"/patients", "/patient/add"})
    public ResponseEntity<Patient> create(@Valid @RequestBody Patient patient) {
        patient.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(patient));
    }

    @PutMapping({"/patients/{id}", "/patient/update/{id}"})
    public ResponseEntity<Patient> update(@PathVariable Long id, @Valid @RequestBody Patient patient) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        patient.setId(id);
        return ResponseEntity.ok(repository.save(patient));
    }

    @DeleteMapping("/patients/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
