package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Warehouse;
import com.warehouse.util.HibernateUtil;

public class WarehouseDao {

    public void save(Warehouse w) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(w);
            tx.commit();
        }
    }

    public Warehouse getById(int id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Warehouse.class, id);
        }
    }
}
