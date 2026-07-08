package com.example.greentrace.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "footprint_report")
public class FootprintReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;

    private double totalEmission;

    private String reportPeriod;

    private LocalDate generatedDate;

    public FootprintReport() {
    }

    public FootprintReport(Long id, String userEmail, double totalEmission,
                           String reportPeriod, LocalDate generatedDate) {
        this.id = id;
        this.userEmail = userEmail;
        this.totalEmission = totalEmission;
        this.reportPeriod = reportPeriod;
        this.generatedDate = generatedDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public double getTotalEmission() {
        return totalEmission;
    }

    public void setTotalEmission(double totalEmission) {
        this.totalEmission = totalEmission;
    }

    public String getReportPeriod() {
        return reportPeriod;
    }

    public void setReportPeriod(String reportPeriod) {
        this.reportPeriod = reportPeriod;
    }

    public LocalDate getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDate generatedDate) {
        this.generatedDate = generatedDate;
    }
}