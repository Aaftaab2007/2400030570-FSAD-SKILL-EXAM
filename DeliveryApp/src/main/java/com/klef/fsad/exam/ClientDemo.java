package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Delivery d = new Delivery();
  d.setId(101);
  d.setName("Aaftaab");
  d.setDate("11-03-2026");
  d.setStatus("active");

  session.save(d);

  tx.commit();

  session.close();
  sf.close();

  System.out.println("Record Inserted");
 }
}