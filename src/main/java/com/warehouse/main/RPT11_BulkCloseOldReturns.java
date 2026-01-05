package com.warehouse.main;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.util.HibernateUtil;

public class RPT11_BulkCloseOldReturns {

    public void execute(LocalDate cutoff) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        Transaction tx = s.beginTransaction();

        int rows = s.createMutationQuery("""
            update ReturnLog r
            set r.status = 'CLOSED'
            where r.status = 'OPEN'
              and r.returnDate < :d
        """)
        .setParameter("d", cutoff)
        .executeUpdate();

        tx.commit();

        System.out.println("Returns closed = " + rows);
        }
    }
}
