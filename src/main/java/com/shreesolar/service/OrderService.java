package com.shreesolar.service;

import com.shreesolar.entity.Order;
import com.shreesolar.entity.User;
import com.shreesolar.entity.Order.OrderStatus;
import com.shreesolar.entity.Order.PaymentStatus;
import com.shreesolar.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Order order) {
        order.setStatus(OrderStatus.Pending);
        order.setPaymentStatus(PaymentStatus.Pending);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order updateOrder(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByCustomer(User customer) {
        return orderRepository.findByCustomer(customer);
    }
}
