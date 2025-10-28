package com.shreesolar.controller;

import com.shreesolar.entity.Order;
import com.shreesolar.entity.Order.OrderStatus;
import com.shreesolar.service.OrderService;
// import com.shreesolar.util.ApiEndpoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create") // ApiEndpoints.CREATE_ORDER
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping("/list") // ApiEndpoints.LIST_ORDERS
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}") // ApiEndpoints.ORDER_BY_ID
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.of(orderService.getOrderById(id));
    }

    @PatchMapping("/update-status/{id}") // ApiEndpoints.UPDATE_ORDER_STATUS
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        Order order = orderService.getOrderById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.Completed);
        return ResponseEntity.ok(orderService.updateOrder(order));
    }
}
