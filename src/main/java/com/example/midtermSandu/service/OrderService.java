package com.example.midtermSandu.service;

import com.example.midtermSandu.model.ItemOrder;
import com.example.midtermSandu.model.Order;
import com.example.midtermSandu.repository.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepo orderRepo;

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + id));
    }

    public Order createOrder(Order order) {
        order.setTotalAmount(calculateTotalAmount(order));
        if (order.getItemOrders() != null) {
            for (ItemOrder io : order.getItemOrders()) {
                io.setOrder(order);
            }
        }
        return orderRepo.save(order);
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order existing = getOrderById(id);
        existing.setItemOrders(updatedOrder.getItemOrders());
        existing.setTotalAmount(calculateTotalAmount(updatedOrder));
        if (existing.getItemOrders() != null) {
            for (ItemOrder io : existing.getItemOrders()) {
                io.setOrder(existing);
            }
        }
        return orderRepo.save(existing);
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepo.delete(order);
    }


    private BigDecimal calculateTotalAmount(Order order) {
        if (order.getItemOrders() == null) return BigDecimal.ZERO;
        return order.getItemOrders().stream()
                .map(io -> io.getItem().getPrice().multiply(BigDecimal.valueOf(io.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
