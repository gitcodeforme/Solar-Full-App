// package com.shreesolar.shree_solar_backend.controller;

// import com.shreesolar.entity.*;
// import com.shreesolar.repository.*;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/test")
// public class TestController {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private LeadRepository leadRepository;

//     @Autowired
//     private ProductRepository productRepository;

//     @Autowired
//     private OrderRepository orderRepository;

//     @Autowired
//     private InstallationRepository installationRepository;

//     @Autowired
//     private BookingRepository bookingRepository;

//     @Autowired
//     private ProjectRepository projectRepository;

//     @Autowired
//     private NotificationRepository notificationRepository;

//     @Autowired
//     private TicketRepository ticketRepository;

//     @Autowired
//     private ReportRepository reportRepository;

//     @GetMapping("/users")
//     public List<User> getUsers() {
//         return userRepository.findAll();
//     }

//     @GetMapping("/leads")
//     public List<Lead> getLeads() {
//         return leadRepository.findAll();
//     }

//     @GetMapping("/products")
//     public List<Product> getProducts() {
//         return productRepository.findAll();
//     }

//     @GetMapping("/orders")
//     public List<Order> getOrders() {
//         return orderRepository.findAll();
//     }

//     @GetMapping("/installations")
//     public List<Installation> getInstallations() {
//         return installationRepository.findAll();
//     }

//     @GetMapping("/bookings")
//     public List<Booking> getBookings() {
//         return bookingRepository.findAll();
//     }

//     @GetMapping("/projects")
//     public List<Project> getProjects() {
//         return projectRepository.findAll();
//     }

//     @GetMapping("/notifications")
//     public List<Notification> getNotifications() {
//         return notificationRepository.findAll();
//     }

//     @GetMapping("/tickets")
//     public List<Ticket> getTickets() {
//         return ticketRepository.findAll();
//     }

//     @GetMapping("/reports")
//     public List<Report> getReports() {
//         return reportRepository.findAll();
//     }
// }

