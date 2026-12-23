package com.medilabo.patient.config;

import com.medilabo.patient.model.Patient;
import com.medilabo.patient.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {
    // Adds representative patients when the database is empty, so the application is immediately testable.
    @Bean
    CommandLineRunner loadPatients(PatientRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(patient("TestNone", "Test", "1966-12-31", "F", "1 Brookside St", "100-222-3333"));
                repository.save(patient("TestBorderline", "Test", "1945-06-24", "M", "2 High St", "200-333-4444"));
                repository.save(patient("TestInDanger", "Test", "2004-06-18", "M", "3 Club Road", "300-444-5555"));
                repository.save(patient("TestEarlyOnset", "Test", "2002-06-28", "F", "4 Valley Dr", "400-555-6666"));
            }
        };
    }

    private Patient patient(String family, String given, String dob, String sex, String address, String phone) {
        Patient patient = new Patient();
        patient.setFamilyName(family);
        patient.setGivenName(given);
        patient.setDateOfBirth(LocalDate.parse(dob));
        patient.setSex(sex);
        patient.setAddress(address);
        patient.setPhone(phone);
        return patient;
    }
}
