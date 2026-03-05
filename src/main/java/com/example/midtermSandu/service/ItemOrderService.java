package com.example.midtermSandu.service;

import com.example.midtermSandu.model.ItemOrder;
import com.example.midtermSandu.model.Order;
import com.example.midtermSandu.repository.ItemOrderRepo;
import com.example.midtermSandu.repository.OrderRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
public class ItemOrderService {
    private final ItemOrderRepo itemOrderRepo;
    private final OrderRepo orderRepo;

    public ItemOrderService(ItemOrderRepo itemOrderRepo, OrderRepo orderRepo) {
        this.itemOrderRepo = itemOrderRepo;
        this.orderRepo = orderRepo;
    }

    public List<ItemOrder> getAllItemOrders() {
        return itemOrderRepo.findAll();
    }

    public ItemOrder getItemOrderById(Long id) {
        return itemOrderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("ItemOrder with id " + id + " not found!"));
    }

    public ItemOrder addItemToOrder(Long orderId, ItemOrder itemOrder) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order with id " + orderId + " not found!"));

        itemOrder.setOrder(order);
        ItemOrder saved = itemOrderRepo.save(itemOrder);
        updateOrderTotal(order);
        return saved;
    }

    public ItemOrder updateItemOrder(Long id, ItemOrder updatedItemOrder) {
        ItemOrder existing = getItemOrderById(id);
        existing.setQuantity(updatedItemOrder.getQuantity());
        existing.setItem(updatedItemOrder.getItem());
        updateOrderTotal(existing.getOrder());
        return itemOrderRepo.save(existing);
    }

    public void deleteItemOrder(Long id) {
        ItemOrder itemOrder = getItemOrderById(id);
        Order order = itemOrder.getOrder();
        itemOrderRepo.delete(itemOrder);
        updateOrderTotal(order);
    }

    private void updateOrderTotal(Order order) {
        BigDecimal total = order.getItemOrders() == null ? BigDecimal.ZERO :
                order.getItemOrders().stream()
                        .map(io -> io.getItem().getPrice().multiply(BigDecimal.valueOf(io.getQuantity())))
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        orderRepo.save(order);
    }
}

