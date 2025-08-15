package com.Koopedi.Spring_boot_crud_examples.Controller;

import com.Koopedi.Spring_boot_crud_examples.entity.Items;

import com.Koopedi.Spring_boot_crud_examples.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ItemsController {

    @Autowired
    private ItemService service;

    @GetMapping("/items")
    public List<Items> findAllItems() {
        return service.getItems();
    }

    @PostMapping("/addItem")
    public Items addItems(@RequestBody Items items) {

        return service.saveItem(items);
    }

    @DeleteMapping("/delete-items/{id}")
    public void deleteItems(@PathVariable("id") int id) {
      service.deleteItem(id);
    }

//    @PostMapping("/addItems")
//    public Items addItems(@RequestBody List<Items> items) {
//        return service.saveItems(items);
//    }
}
