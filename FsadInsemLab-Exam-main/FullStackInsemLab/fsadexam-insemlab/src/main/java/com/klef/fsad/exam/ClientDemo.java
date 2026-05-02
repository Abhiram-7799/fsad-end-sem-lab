package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Step 1: Create Configuration object
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Step 2: Create SessionFactory
        SessionFactory sf = cfg.buildSessionFactory();

        // Step 3: Open Session
        Session session = sf.openSession();

        // =========================
        // INSERT OPERATION
        // =========================

        Transaction tx = session.beginTransaction();

        Supplier supplier = new Supplier();
        supplier.setName("ABC Suppliers");
        supplier.setDescription("Electronics Supplier");
        supplier.setDate(new Date());
        supplier.setStatus("Active");
        supplier.setEmail("abc@gmail.com");
        supplier.setPhone("9876543210");

        session.save(supplier);

        tx.commit();

        System.out.println("Supplier Inserted Successfully");

        // =========================
        // UPDATE OPERATION
        // =========================

        Transaction tx2 = session.beginTransaction();

        int id = supplier.getId(); // get inserted supplier id

        Supplier s = session.get(Supplier.class, id);

        if(s != null)
        {
            s.setName("XYZ Suppliers");
            s.setStatus("Inactive");

            session.update(s);

            System.out.println("Supplier Updated Successfully");
        }
        else
        {
            System.out.println("Supplier Not Found");
        }

        tx2.commit();

        // Step 4: Close session
        session.close();
        sf.close();
    }
}