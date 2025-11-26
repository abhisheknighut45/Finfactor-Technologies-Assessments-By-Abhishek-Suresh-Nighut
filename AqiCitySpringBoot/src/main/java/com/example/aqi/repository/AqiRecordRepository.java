package com.example.aqi.repository;


import com.example.aqi.model.AqiRecord;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AqiRecordRepository extends JpaRepository<AqiRecord, Long> {
}