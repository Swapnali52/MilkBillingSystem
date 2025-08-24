package com.milkbilling.dao;

import com.milkbilling.model.MilkRecord;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MilkRecordDao {

    @Autowired
    private SessionFactory sessionFactory;

    public boolean saveMilkRecord(MilkRecord milkRecord) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(milkRecord);
            tx.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public MilkRecord getMilkRecord(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(MilkRecord.class, id);
        }
    }

    public boolean updateMilkRecord(MilkRecord milkRecord) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(milkRecord);
            tx.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteMilkRecord(int id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            MilkRecord milkRecord = session.get(MilkRecord.class, id);
            if (milkRecord != null) {
                session.delete(milkRecord);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
