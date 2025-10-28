package com.shreesolar.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @Enumerated(EnumType.STRING)
    private BookingType type; // Site Visit / Consultation

    private String address;
    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "staff_assigned_id")
    private User staffAssigned;

    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.Pending;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }

    public BookingType  getType() { return type; }
    public void setType(BookingType type) { this.type = type; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public User getStaffAssigned() { return staffAssigned; }
    public void setStaffAssigned(User staffAssigned) { this.staffAssigned = staffAssigned; }

    public BookingStatus  getStatus() { return status; }
    public void setStatus(BookingStatus  status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public enum BookingType {
        site_visit, consultation
    }

    public enum BookingStatus {
        Pending, Confirmed, Completed
    }
}
