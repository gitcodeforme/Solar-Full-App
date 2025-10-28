package com.shreesolar.repository;

import com.shreesolar.entity.Booking;
import com.shreesolar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomer(User customer);
    List<Booking> findByStaffAssigned(User staff);
}
