package com.milkbilling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.milkbilling.dao.RateTableDao;
import com.milkbilling.model.RateTable;

@Service
public class RateTableService {

    @Autowired
    private RateTableDao dao;

    public String addRate(RateTable rateTable) {
        int id = dao.addRate(rateTable);
        if (id > 0) {
            return "Rate added successfully with ID: " + id;
        }
        return "Failed to add rate";
    }

    public String deleteRateById(int id) {
        if (dao.deleteRateById(id)) {
            return "Rate deleted successfully";
        }
        return "Rate not found";
    }

    public String updateRate(int id, RateTable rateTable) {
        if (dao.updateRate(id, rateTable)) {
            return "Rate updated successfully";
        }
        return "Update failed";
    }

    public RateTable getRateById(int id) {
        return dao.getRateById(id);
    }
}
