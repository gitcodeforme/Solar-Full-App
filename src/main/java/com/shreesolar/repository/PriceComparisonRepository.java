package com.shreesolar.repository;

import com.shreesolar.entity.PriceComparison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceComparisonRepository extends JpaRepository<PriceComparison, Long> {
}
