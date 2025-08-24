package com.milkbilling.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.milkbilling.model.RateTable;
import com.milkbilling.service.RateTableService;

@RestController
@RequestMapping("/rates")
public class RateTableController {

    @Autowired
    private RateTableService service;

    @PostMapping("/add")
    public String addRate(@RequestBody RateTable rateTable) {
        return service.addRate(rateTable);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteRateById(@PathVariable int id) {
        return service.deleteRateById(id);
    }

    @PutMapping("/update/{id}")
    public String updateRate(@PathVariable int id, @RequestBody RateTable rateTable) {
        return service.updateRate(id, rateTable);
    }

    @GetMapping("/get/{id}")
    public RateTable getRateById(@PathVariable int id) {
        return service.getRateById(id);
    }
}
