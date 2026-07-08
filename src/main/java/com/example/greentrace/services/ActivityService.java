package com.example.greentrace.services;

import com.example.greentrace.entity.CarbonActivity;
import com.example.greentrace.repository.CarbonActivityRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityService {

    @Autowired
    private CarbonActivityRepository repository;

    public CarbonActivity saveActivity(CarbonActivity activity) {
        return repository.save(activity);
    }

    public List<CarbonActivity> getAllActivities() {
        return repository.findAll();
    }

    public Optional<CarbonActivity> getActivityById(Long id) {
        return repository.findById(id);
    }

    public CarbonActivity updateActivity(Long id, CarbonActivity activity) {

        CarbonActivity existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setActivityType(activity.getActivityType());
            existing.setEmissionValue(activity.getEmissionValue());
            existing.setDescription(activity.getDescription());
            existing.setActivityDate(activity.getActivityDate());
            existing.setUserEmail(activity.getUserEmail());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteActivity(Long id) {
        repository.deleteById(id);
    }
}