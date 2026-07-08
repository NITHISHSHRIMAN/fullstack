package com.example.greentrace.controller;

import com.example.greentrace.entity.FootprintReport;
import com.example.greentrace.repository.FootprintReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    @Autowired
    private FootprintReportRepository repository;

    // Add Report
    @PostMapping("/addReport")
    public FootprintReport saveReport(
            @RequestBody FootprintReport report) {

        return repository.save(report);
    }

    // Get All Reports
    @GetMapping
    public List<FootprintReport> getAllReports() {
        return repository.findAll();
    }

    // Get Report By ID
    @GetMapping("/{id}")
    public FootprintReport getReportById(
            @PathVariable Long id) {

        return repository.findById(id).orElse(null);
    }

    // Update Report
    @PutMapping("/{id}")
    public FootprintReport updateReport(
            @PathVariable Long id,
            @RequestBody FootprintReport updatedReport) {

        FootprintReport report =
                repository.findById(id).orElse(null);

        if (report != null) {
            report.setUserEmail(updatedReport.getUserEmail());
            report.setTotalEmission(updatedReport.getTotalEmission());
            report.setReportPeriod(updatedReport.getReportPeriod());
            report.setGeneratedDate(updatedReport.getGeneratedDate());

            return repository.save(report);
        }

        return null;
    }

    // Delete Report
    @DeleteMapping("/{id}")
    public String deleteReport(
            @PathVariable Long id) {

        repository.deleteById(id);
        return "FootprintReport deleted successfully.";
    }
}