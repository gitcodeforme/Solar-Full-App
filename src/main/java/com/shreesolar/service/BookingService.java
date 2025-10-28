package com.shreesolar.service;

import com.shreesolar.entity.Booking;
import com.shreesolar.entity.User;
import com.shreesolar.entity.Booking.BookingStatus;
import com.shreesolar.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Create new booking
    public Booking createBooking(Booking booking) {
        booking.setStatus(BookingStatus.Pending);
        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    // Update booking
    public Booking updateBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Get bookings by customer
    public List<Booking> getBookingsByCustomer(User customer) {
        return bookingRepository.findByCustomer(customer);
    }

    // Get bookings by assigned staff
    public List<Booking> getBookingsByStaff(User staff) {
        return bookingRepository.findByStaffAssigned(staff);
    }

    // Update booking status
    public Booking updateBookingStatus(Long id, String status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(BookingStatus.Completed);
        return bookingRepository.save(booking);
    }
}
