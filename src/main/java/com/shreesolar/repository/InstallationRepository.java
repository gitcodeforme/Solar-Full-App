package com.shreesolar.repository;

import com.shreesolar.entity.Installation;
import com.shreesolar.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstallationRepository extends JpaRepository<Installation, Long> {
    List<Installation> findByOrder(Order order);
}
