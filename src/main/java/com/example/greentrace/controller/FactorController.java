package com.example.greentrace.controller;

import com.example.greentrace.entity.EmissionFactor;
import com.example.greentrace.repository.EmissionFactorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/factors")
@CrossOrigin("*")
public class FactorController {

    @Autowired
    private EmissionFactorRepository repository;

    @PostMapping
    public EmissionFactor saveFactor(
            @RequestBody EmissionFactor factor) {

        return repository.save(factor);
    }

    @GetMapping
    public List<EmissionFactor> getAllFactors() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EmissionFactor getFactorById(
            @PathVariable Long id) {

        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public EmissionFactor updateFactor(
            @PathVariable Long id,
            @RequestBody EmissionFactor updatedFactor) {

        EmissionFactor factor =
                repository.findById(id).orElse(null);

        if (factor != null) {
            factor.setCategory(updatedFactor.getCategory());
            factor.setActivityType(updatedFactor.getActivityType());
            factor.setUnit(updatedFactor.getUnit());
            factor.setKgCo2PerUnit(updatedFactor.getKgCo2PerUnit());
            factor.setEffectiveYear(updatedFactor.getEffectiveYear());

            return repository.save(factor);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteFactor(
            @PathVariable Long id) {

        repository.deleteById(id);
        return "EmissionFactor deleted successfully.";
    }
}
