package com.medilabo.notes.repository;

import com.medilabo.notes.model.PatientNote;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Collection;
import java.util.List;

public interface PatientNoteRepository extends MongoRepository<PatientNote, String> {
    List<PatientNote> findByPatientIdOrderByIdAsc(Long patientId);
    List<PatientNote> findByPatientIdIn(Collection<Long> patientIds);
}
