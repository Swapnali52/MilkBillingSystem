package com.milkbilling.service;

import com.milkbilling.dao.MilkRecordDao;
import com.milkbilling.model.MilkRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MilkRecordService {

    @Autowired
    private MilkRecordDao milkRecordDao;

    public String addMilkRecord(MilkRecord milkRecord) {
        return milkRecordDao.saveMilkRecord(milkRecord) ? "Milk Record saved successfully!" : "Failed to save Milk Record!";
    }

    public MilkRecord getMilkRecord(int id) {
        return milkRecordDao.getMilkRecord(id);
    }

    public String updateMilkRecord(MilkRecord milkRecord) {
        return milkRecordDao.updateMilkRecord(milkRecord) ? "Milk Record updated successfully!" : "Failed to update Milk Record!";
    }

    public String deleteMilkRecord(int id) {
        return milkRecordDao.deleteMilkRecord(id) ? "Milk Record deleted successfully!" : "Failed to delete Milk Record!";
    }
}
