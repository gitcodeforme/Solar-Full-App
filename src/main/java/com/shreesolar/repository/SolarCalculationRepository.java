package com.shreesolar.repository;

import com.shreesolar.entity.SolarCalculation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolarCalculationRepository extends JpaRepository<SolarCalculation, Long> {
}
