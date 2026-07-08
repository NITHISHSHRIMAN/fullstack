package com.example.greentrace.repository;

import com.example.greentrace.entity.FootprintReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FootprintReportRepository extends JpaRepository<FootprintReport, Long> {

    List<FootprintReport> findByUserEmail(String userEmail);
}