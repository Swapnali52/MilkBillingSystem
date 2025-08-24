package com.milkbilling.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.milkbilling.model.RateTable;

@Repository
public class RateTableDao {

    @Autowired
    private SessionFactory factory;

    public int addRate(RateTable rateTable) {
        Session session = factory.openSession();
        int id = (int) session.save(rateTable);
        session.beginTransaction().commit();
        return id;
    }

    public boolean deleteRateById(int id) {
        Session session = factory.openSession();
        RateTable rate = session.get(RateTable.class, id);
        if (rate != null) {
            session.delete(rate);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public boolean updateRate(int id, RateTable rateTable) {
        Session session = factory.openSession();
        RateTable existing = session.get(RateTable.class, id);
        if (existing != null) {
            existing.setFat(rateTable.getFat());
            existing.setSnf(rateTable.getSnf());
            existing.setRate(rateTable.getRate());
            session.update(existing);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public RateTable getRateById(int id) {
        Session session = factory.openSession();
        return session.get(RateTable.class, id);
    }
}
