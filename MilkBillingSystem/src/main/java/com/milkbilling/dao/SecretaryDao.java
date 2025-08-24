package com.milkbilling.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.milkbilling.model.Secretary;

@Repository
public class SecretaryDao {
    
    @Autowired
    SessionFactory factory;

    public int addSecretary(Secretary secretary) {
        Session session = factory.openSession();
        int id = (int) session.save(secretary);
        session.beginTransaction().commit();
        return id;
    }

    public boolean deleteSecretaryById(int id) {
        Session session = factory.openSession();
        Secretary s1 = (Secretary) session.get(Secretary.class, id);
        if (s1 != null) {
            session.delete(s1);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public boolean updateSecretary(int id, Secretary secretary) {
        Session session = factory.openSession();
        Secretary s1 = (Secretary) session.get(Secretary.class, id);
        if (s1 != null) {
            s1.setName(secretary.getName());
            s1.setPassword(secretary.getPassword());
            s1.setMob(secretary.getMob());
            s1.setAddress(secretary.getAddress());
            session.save(s1);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public Secretary getSecretaryById(int id) {
        Session session = factory.openSession();
        return session.get(Secretary.class, id);
    }
}
