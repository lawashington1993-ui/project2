package com.medilabo.frontend.controller;

import com.medilabo.frontend.model.Patient;
import com.medilabo.frontend.model.PatientNote;
import com.medilabo.frontend.model.RiskReport;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Controller
public class PatientUiController {
    // Handles browser pages and calls backend APIs only through Spring Cloud Gateway.
    private final WebClient gatewayClient;

    public PatientUiController(WebClient gatewayClient) {
        this.gatewayClient = gatewayClient;
    }

    @GetMapping("/")
    public String redirect() {
        return "redirect:/patients";
    }

    @GetMapping("/patients")
    public String list(Model model) {
        Patient[] patients = gatewayClient.get().uri("/patient")
                .retrieve().bodyToMono(Patient[].class).block();
        model.addAttribute("patients", patients == null ? List.of() : List.of(patients));
        model.addAttribute("patient", new Patient());
        return "patients";
    }

    @GetMapping("/patients/{id}")
    public String details(@PathVariable Long id, Model model) {
        Patient patient = gatewayClient.get().uri("/patient/" + id)
                .retrieve().bodyToMono(Patient.class).block();
        PatientNote[] notes = gatewayClient.get().uri("/patHistory/" + id)
                .retrieve().bodyToMono(PatientNote[].class).block();
        RiskReport risk = gatewayClient.get().uri("/assess/" + id)
                .retrieve().bodyToMono(RiskReport.class).block();
        model.addAttribute("patient", patient);
        model.addAttribute("notes", notes == null ? List.of() : List.of(notes));
        model.addAttribute("risk", risk);
        model.addAttribute("newNote", new PatientNote());
        return "patient-details";
    }

    @PostMapping("/patients")
    public String create(@ModelAttribute Patient patient) {
        gatewayClient.post().uri("/patient/add")
                .bodyValue(patient).retrieve().bodyToMono(Patient.class).block();
        return "redirect:/patients";
    }

    @PostMapping("/patients/{id}/update")
    public String update(@PathVariable Long id, @ModelAttribute Patient patient) {
        gatewayClient.put().uri("/patient/update/" + id)
                .bodyValue(patient).retrieve().bodyToMono(Patient.class).block();
        return "redirect:/patients/" + id;
    }

    @PostMapping("/patients/{id}/notes")
    public String addNote(@PathVariable Long id, @ModelAttribute PatientNote note) {
        note.setPatientId(id);
        gatewayClient.post().uri("/patHistory/add")
                .bodyValue(note).retrieve().bodyToMono(PatientNote.class).block();
        return "redirect:/patients/" + id;
    }
}
