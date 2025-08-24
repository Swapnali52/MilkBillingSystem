package com.milkbilling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.milkbilling.dao.OrganizationDao;
import com.milkbilling.model.Organization;

@Service
public class OrganizationService {

    @Autowired
    OrganizationDao dao;

    public String addOrganization(Organization org) {
        long id = dao.addOrganization(org);
        if (id > 0) {
            return "Organization registered successfully with ID: " + id;
        } else {
            return "Organization registration failed!";
        }
    }

    public String deleteOrganizationById(long id) {
        if (dao.deleteOrganizationById(id)) {
            return "Organization deleted successfully!";
        } else {
            return "Organization not found!";
        }
    }

    public String updateOrganization(long id, Organization org) {
        if (dao.updateOrganization(id, org)) {
            return "Organization updated successfully!";
        } else {
            return "Organization update failed!";
        }
    }

    public Organization getOrganizationById(long id) {
        return dao.getOrganizationById(id);
    }
}
