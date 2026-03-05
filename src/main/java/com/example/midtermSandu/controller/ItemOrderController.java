package com.example.midtermSandu.controller;

import com.example.midtermSandu.model.ItemOrder;
import com.example.midtermSandu.service.ItemOrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/itemOrders")
public class ItemOrderController {
    private final ItemOrderService itemOrderService;

    public ItemOrderController(ItemOrderService itemOrderService) {
        this.itemOrderService = itemOrderService;
    }

    @GetMapping
    public List<ItemOrder> getAllItemOrders() {
        return itemOrderService.getAllItemOrders();
    }

    @GetMapping("/{id}")
    public ItemOrder getItemOrderById(@PathVariable Long id) {
        return itemOrderService.getItemOrderById(id);
    }

    @PostMapping("/order/{orderId}")
    public ItemOrder addItemToOrder(@PathVariable Long orderId, @RequestBody ItemOrder itemOrder) {
        return itemOrderService.addItemToOrder(orderId, itemOrder);
    }

    @PutMapping("/{id}")
    public ItemOrder updateItemOrder(@PathVariable Long id, @RequestBody ItemOrder itemOrder) {
        return itemOrderService.updateItemOrder(id, itemOrder);
    }

    @DeleteMapping("/{id}")
    public String deleteItemOrder(@PathVariable Long id) {
        itemOrderService.deleteItemOrder(id);
        return "ItemOrder with id " + id + " was deleted successfully.";
    }
}
