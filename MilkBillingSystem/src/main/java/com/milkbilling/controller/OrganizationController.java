package com.milkbilling.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.milkbilling.model.Organization;
import com.milkbilling.service.OrganizationService;

@RestController
@RequestMapping("/organizations")
public class OrganizationController {

    @Autowired
    OrganizationService service;

    @PostMapping("/add")
    public String addOrganization(@RequestBody Organization org) {
        return service.addOrganization(org);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteOrganization(@PathVariable long id) {
        return service.deleteOrganizationById(id);
    }

    @PutMapping("/update/{id}")
    public String updateOrganization(@PathVariable long id, @RequestBody Organization org) {
        return service.updateOrganization(id, org);
    }

    @GetMapping("/get/{id}")
    public Organization getOrganizationById(@PathVariable long id) {
        return service.getOrganizationById(id);
    }
}
