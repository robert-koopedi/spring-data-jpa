package com.Koopedi.Spring_boot_crud_examples.service;

import com.Koopedi.Spring_boot_crud_examples.entity.Items;
import com.Koopedi.Spring_boot_crud_examples.repository.ItemsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ItemService {

    @Autowired
    private ItemsRepository repository;

    public Items saveItem(Items item) {
        return repository.save(item);
    }

//    public List<Item> saveItems(List<Item> items) {
//        return repository.saveAll(items);
//    }

    public List<Items> getItems() {
        return repository.findAll();
    }

    public Optional<Items> getItemsById(int id) {
        return repository.findById(id);
    }

    public List<Items> getItemByName(String name) {
        return repository.findAllByName(name);
    }

    public void deleteItem(int id) {
        repository.deleteById(id);
//        return "Item removed !! ID: " + id;
    }
}
