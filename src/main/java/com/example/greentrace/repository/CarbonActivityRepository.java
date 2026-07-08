package com.example.greentrace.repository;

import com.example.greentrace.entity.CarbonActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarbonActivityRepository extends JpaRepository<CarbonActivity, Long> {

    List<CarbonActivity> findByUserEmail(String userEmail);
}