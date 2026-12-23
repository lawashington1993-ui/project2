package com.medilabo.risk.controller;

import com.medilabo.risk.model.RiskReport;
import com.medilabo.risk.service.RiskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RiskController {
    // Converts a patient ID into a diabetes risk report for the gateway and frontend.
    private final RiskService riskService;

    public RiskController(RiskService riskService) {
        this.riskService = riskService;
    }

    @GetMapping({"/assess/{patientId}", "/risk/patient/{patientId}"})
    public ResponseEntity<RiskReport> assess(@PathVariable Long patientId) {
        try {
            return ResponseEntity.ok(riskService.assess(patientId));
        } catch (RiskService.PatientNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
