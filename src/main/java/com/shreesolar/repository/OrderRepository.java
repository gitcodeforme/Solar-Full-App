package com.shreesolar.repository;

import com.shreesolar.entity.Order;
import com.shreesolar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(User customer);
}

