package com.milkbilling.controller;

import com.milkbilling.model.MilkRecord;
import com.milkbilling.service.MilkRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/milkrecords")
public class MilkRecordController {

    @Autowired
    private MilkRecordService milkRecordService;

    @PostMapping("/add-milkrecord")
    public String addMilkRecord(@RequestBody MilkRecord milkRecord) {
        return milkRecordService.addMilkRecord(milkRecord);
    }

    @GetMapping("/get-milkrecord/{id}")
    public MilkRecord getMilkRecord(@PathVariable int id) {
        return milkRecordService.getMilkRecord(id);
    }

    @PutMapping("/update-milkrecord/{id}")
    public String updateMilkRecord(@PathVariable int id, @RequestBody MilkRecord milkRecord) {
        milkRecord.setEntryId(id);
        return milkRecordService.updateMilkRecord(milkRecord);
    }

    @DeleteMapping("/delete-milkrecord/{id}")
    public String deleteMilkRecord(@PathVariable int id) {
        return milkRecordService.deleteMilkRecord(id);
    }
}
