package com.example.greentrace.services;

import com.example.greentrace.entity.EmissionFactor;
import com.example.greentrace.repository.EmissionFactorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FactorService {

    @Autowired
    private EmissionFactorRepository repository;

    public EmissionFactor saveFactor(EmissionFactor factor) {
        return repository.save(factor);
    }

    public List<EmissionFactor> getAllFactors() {
        return repository.findAll();
    }

    public Optional<EmissionFactor> getFactorById(Long id) {
        return repository.findById(id);
    }

    public EmissionFactor updateFactor(Long id, EmissionFactor factor) {

        EmissionFactor existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emission Factor not found"));

        existing.setCategory(factor.getCategory());
        existing.setActivityType(factor.getActivityType());
        existing.setUnit(factor.getUnit());
        existing.setKgCo2PerUnit(factor.getKgCo2PerUnit());
        existing.setEffectiveYear(factor.getEffectiveYear());

        return repository.save(existing);
    }

    public void deleteFactor(Long id) {
        repository.deleteById(id);
    }
}