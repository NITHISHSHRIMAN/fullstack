package com.example.greentrace.services;

import com.example.greentrace.entity.FootprintReport;
import com.example.greentrace.repository.FootprintReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReportService {

    @Autowired
    private FootprintReportRepository repository;

    public FootprintReport saveReport(FootprintReport report) {
        return repository.save(report);
    }

    public List<FootprintReport> getAllReports() {
        return repository.findAll();
    }

    public Optional<FootprintReport> getReportById(Long id) {
        return repository.findById(id);
    }

    public void deleteReport(Long id) {
        repository.deleteById(id);
    }
}
