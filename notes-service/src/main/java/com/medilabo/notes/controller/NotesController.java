package com.medilabo.notes.controller;

import com.medilabo.notes.model.PatientNote;
import com.medilabo.notes.repository.PatientNoteRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NotesController {
    // Exposes the Sprint 2 note history and add-note endpoints used by the gateway and frontend.
    private final PatientNoteRepository repository;

    public NotesController(PatientNoteRepository repository) {
        this.repository = repository;
    }

    @GetMapping({"/patHistory/{patientId}", "/notes/patient/{patientId}"})
    public List<PatientNote> history(@PathVariable Long patientId) {
        return repository.findByPatientIdOrderByIdAsc(patientId);
    }

    @PostMapping({"/patHistory/add", "/notes"})
    public ResponseEntity<PatientNote> add(@Valid @RequestBody PatientNote note) {
        note.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(note));
    }
}
