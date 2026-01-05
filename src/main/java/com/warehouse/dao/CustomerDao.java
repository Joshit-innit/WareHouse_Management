package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Customer;
import com.warehouse.util.HibernateUtil;

public class CustomerDao {

    public void save(Customer c) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(c);
            tx.commit();
        }
    }
}
