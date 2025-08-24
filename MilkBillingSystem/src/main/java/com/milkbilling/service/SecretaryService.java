package com.milkbilling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.milkbilling.dao.SecretaryDao;
import com.milkbilling.model.Secretary;

@Service
public class SecretaryService {
    
    @Autowired
    SecretaryDao dao;

    public String addSecretary(Secretary secretary) {
        int id = dao.addSecretary(secretary);
        if (id > 0) {
            return "Secretary registered successfully with ID: " + id;
        } else {
            return "Not Registered";
        }
    }

    public String deleteSecretaryById(int id) {
        if (dao.deleteSecretaryById(id)) {
            return "Secretary Deleted Successfully";
        } else {
            return "Secretary Deletion Failed";
        }
    }

    public String updateSecretary(int id, Secretary secretary) {
        if (dao.updateSecretary(id, secretary)) {
            return "Secretary Updated Successfully";
        } else {
            return "Secretary Update Failed";
        }
    }

    public Secretary getSecretaryById(int id) {
        return dao.getSecretaryById(id);
    }
}
