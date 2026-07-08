package com.example.greentrace.controller;

import com.example.greentrace.entity.CarbonActivity;
import com.example.greentrace.services.ActivityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin("*")
public class ActivityController {

    @Autowired
    private ActivityService service;

    @PostMapping("/hello")
    public CarbonActivity saveActivity(@RequestBody CarbonActivity activity) {
        return service.saveActivity(activity);
    }

    @GetMapping
    public List<CarbonActivity> getAllActivities() {
        return service.getAllActivities();
    }

    @GetMapping("/{id}")
    public CarbonActivity getActivityById(@PathVariable Long id) {
        return service.getActivityById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public CarbonActivity updateActivity(
            @PathVariable Long id,
            @RequestBody CarbonActivity updatedActivity) {

        CarbonActivity activity =
                service.getActivityById(id).orElse(null);

        if (activity != null) {

            activity.setActivityType(updatedActivity.getActivityType());
            activity.setEmissionValue(updatedActivity.getEmissionValue());
            activity.setDescription(updatedActivity.getDescription());
            activity.setActivityDate(updatedActivity.getActivityDate());
            activity.setUserEmail(updatedActivity.getUserEmail());

            return service.saveActivity(activity);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteActivity(@PathVariable Long id) {
        service.deleteActivity(id);
        return "CarbonActivity deleted successfully.";
    }
}