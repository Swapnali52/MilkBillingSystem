package com.milkbilling.dao;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.milkbilling.model.Organization;

@Repository
public class OrganizationDao {

    @Autowired
    SessionFactory factory;

    public long addOrganization(Organization org) {
        Session session = factory.openSession();
        long id = (long) session.save(org);
        session.beginTransaction().commit();
        return id;
    }

    public boolean deleteOrganizationById(long id) {
        Session session = factory.openSession();
        Organization org = session.get(Organization.class, id);
        if (org != null) {
            session.remove(org);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public boolean updateOrganization(long id, Organization org) {
        Session session = factory.openSession();
        Organization dbOrg = session.get(Organization.class, id);
        if (dbOrg != null) {
            dbOrg.setName(org.getName());
            dbOrg.setEmail(org.getEmail());
            dbOrg.setPassword(org.getPassword());
            dbOrg.setAddress(org.getAddress());
            session.saveOrUpdate(dbOrg);
            session.beginTransaction().commit();
            return true;
        }
        return false;
    }

    public Organization getOrganizationById(long id) {
        Session session = factory.openSession();
        return session.get(Organization.class, id);
    }
}

