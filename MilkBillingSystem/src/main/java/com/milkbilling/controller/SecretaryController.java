package com.milkbilling.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.milkbilling.model.Secretary;
import com.milkbilling.service.SecretaryService;

@RestController
@RequestMapping("/secretary")
public class SecretaryController {

    @Autowired
    SecretaryService service;

    @PostMapping("/add-secretary")
    public String addSecretary(@RequestBody Secretary secretary) {
        return service.addSecretary(secretary);
    }

    @DeleteMapping("/delete-secretary/{id}")
    public String deleteSecretary(@PathVariable int id) {
        return service.deleteSecretaryById(id);
    }

    @PutMapping("/update-secretary/{id}")
    public String updateSecretary(@PathVariable int id, @RequestBody Secretary secretary) {
        return service.updateSecretary(id, secretary);
    }

    @GetMapping("/get-secretary/{id}")
    public Secretary getSecretaryById(@PathVariable int id) {
        return service.getSecretaryById(id);
    }
}
