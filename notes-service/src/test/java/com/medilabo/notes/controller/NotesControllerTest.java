package com.medilabo.notes.controller;

import com.medilabo.notes.model.PatientNote;
import com.medilabo.notes.repository.PatientNoteRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class NotesControllerTest {
    @Test
    void shouldRetrieveNotesForPatient() {
        PatientNoteRepository repository = mock(PatientNoteRepository.class);
        PatientNote note = note();
        when(repository.findByPatientIdOrderByIdAsc(1L)).thenReturn(List.of(note));

        var notes = new NotesController(repository).history(1L);

        assertEquals(1, notes.size());
        assertEquals("Abnormal cholesterol", notes.get(0).getNote());
    }

    @Test
    void shouldCreateNote() {
        PatientNoteRepository repository = mock(PatientNoteRepository.class);
        PatientNote note = note();
        when(repository.save(note)).thenReturn(note);

        var response = new NotesController(repository).add(note);

        assertEquals(201, response.getStatusCode().value());
        verify(repository).save(note);
    }

    private PatientNote note() {
        PatientNote note = new PatientNote();
        note.setPatientId(1L);
        note.setNote("Abnormal cholesterol");
        return note;
    }
}
