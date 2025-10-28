package com.shreesolar.repository;

import com.shreesolar.entity.Ticket;
import com.shreesolar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByCustomer(User customer);
}
