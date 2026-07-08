package com.example.greentrace.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "carbon_activity")
public class CarbonActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String activityType;

    private double emissionValue;

    private String description;

    private LocalDate activityDate;

    private String userEmail;

    public CarbonActivity() {
    }

    public CarbonActivity(Long id, String activityType, double emissionValue,
                          String description, LocalDate activityDate, String userEmail) {
        this.id = id;
        this.activityType = activityType;
        this.emissionValue = emissionValue;
        this.description = description;
        this.activityDate = activityDate;
        this.userEmail = userEmail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public double getEmissionValue() {
        return emissionValue;
    }

    public void setEmissionValue(double emissionValue) {
        this.emissionValue = emissionValue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(LocalDate activityDate) {
        this.activityDate = activityDate;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}