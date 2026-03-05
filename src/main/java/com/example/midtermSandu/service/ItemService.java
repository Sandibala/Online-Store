package com.example.midtermSandu.service;

import com.example.midtermSandu.model.Category;
import com.example.midtermSandu.model.Item;
import com.example.midtermSandu.repository.CategoryRepo;
import com.example.midtermSandu.repository.ItemRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {
    private final ItemRepo itemRepo;

    private final List<Item> items = new ArrayList<>();
    private final CategoryRepo categoryRepo;

    public ItemService(ItemRepo itemRepository, CategoryRepo categoryRepo){
        this.itemRepo = itemRepository;
        this.categoryRepo = categoryRepo;
    }

    public List<Item> getAllItems() {
        return itemRepo.findAll();
    }

    public Item getItemById(Long id) {
        return itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(id + " This item is not found!!!"));
    }

    public Item createItem(Item item) {
        return itemRepo.save(item);
    }

    public Item updateItem(Long id, Item updateItem){
        Item itemExist = itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item with id " + id + " not found!"));

        if (updateItem.getName() != null){
            itemExist.setName(updateItem.getName());
        }

        if (updateItem.getPrice() != null){
            itemExist.setPrice(updateItem.getPrice());
        }
        if (updateItem.getCategory() != null && updateItem.getCategory().getId() != null){
            Category category = categoryRepo.findById(updateItem.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category with id " + updateItem.getCategory().getId() + " not found!"));
            itemExist.setCategory(category);
        }
        return itemRepo.save(itemExist);
    }


    public void deleteItem(Long id) {
        Item item = itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item with id " + id + " not found!"));
        itemRepo.delete(item);
    }
}
