package com.medilabo.notes.config;

import com.medilabo.notes.model.PatientNote;
import com.medilabo.notes.repository.PatientNoteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.CommandLineRunner;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DataLoaderTest {
    @Test
    void shouldLoadAllNineOfficialNotesWhenDatabaseIsEmpty() throws Exception {
        PatientNoteRepository repository = mock(PatientNoteRepository.class);
        when(repository.count()).thenReturn(0L);
        CommandLineRunner loader = new DataLoader().loadNotes(
                repository, new DefaultApplicationArguments(new String[0]));

        loader.run();

        verify(repository).saveAll(argThat(notes -> {
            List<PatientNote> savedNotes = StreamSupport.stream(notes.spliterator(), false).toList();
            assertEquals(9, savedNotes.size());
            assertEquals(Map.of(1L, 1L, 2L, 2L, 3L, 2L, 4L, 4L),
                    savedNotes.stream().collect(Collectors.groupingBy(
                            PatientNote::getPatientId, Collectors.counting())));
            return true;
        }));
    }

    @Test
    void shouldReplaceOnlyOfficialTestPatientNotesWhenExplicitlyRequested() throws Exception {
        PatientNoteRepository repository = mock(PatientNoteRepository.class);
        when(repository.findByPatientIdIn(any())).thenReturn(List.of());
        CommandLineRunner loader = new DataLoader().loadNotes(
                repository, new DefaultApplicationArguments("--seed-official-test-data=true"));

        loader.run();

        verify(repository).findByPatientIdIn(List.of(1L, 2L, 3L, 4L));
        verify(repository).deleteAll(List.of());
        verify(repository).saveAll(any());
    }
}
