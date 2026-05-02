package com.klef.fsad.exam.dao;

import com.klef.fsad.exam.model.Service;
import com.klef.fsad.exam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ServiceDAO {

    public void insert(Service s){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(s);
        tx.commit();
        session.close();
    }

    public int update(int id, String name, String status){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Query q = session.createQuery("update Service set name=:name, status=:status where id=:id");
        q.setParameter("name", name);
        q.setParameter("status", status);
        q.setParameter("id", id);

        int res = q.executeUpdate();
        tx.commit();
        session.close();
        return res;
    }
}