package com.MyProject.marketplace_system.service;

//package com.example.marketplace.service;

import com.MyProject.marketplace_system.entity.Item;
import com.MyProject.marketplace_system.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // CREATE
    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    // GET ALL
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // GET BY ID
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    // UPDATE
    public Item updateItem(Long id, Item updatedItem) {
        Item item = itemRepository.findById(id).orElseThrow();

        item.setTitle(updatedItem.getTitle());
        item.setDescription(updatedItem.getDescription());
        item.setPrice(updatedItem.getPrice());

        return itemRepository.save(item);
    }

    // DELETE
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
