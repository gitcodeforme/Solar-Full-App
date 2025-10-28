package com.shreesolar.controller;

import com.shreesolar.entity.Ticket;
import com.shreesolar.service.TicketService;
// import com.shreesolar.util.ApiEndpoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/create") // ApiEndpoints.CREATE_TICKET
    public ResponseEntity<Ticket> createTicket(@RequestBody Ticket ticket) {
        return ResponseEntity.ok(ticketService.createTicket(ticket));
    }

    @GetMapping("/list") // ApiEndpoints.LIST_TICKETS
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @GetMapping("/{id}") // ApiEndpoints.TICKET_BY_ID
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ResponseEntity.of(ticketService.getTicketById(id));
    }

    @PatchMapping("/update-status/{id}") // ApiEndpoints.UPDATE_TICKET_STATUS
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(ticketService.updateTicketStatus(id, status));
    }
}
