package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf = new Configuration()
    .configure("hibernate.cfg.xml")
    .buildSessionFactory();

  Session session = sf.openSession();

  // INSERT
  Transaction tx = session.beginTransaction();

  Service s = new Service();
  s.setName("Water Service");
  s.setStatus("Active");
  s.setDate(new Date());

  session.save(s);
  tx.commit();

  System.out.println("Inserted");

  // UPDATE (HQL)
  tx = session.beginTransaction();

  Query q = session.createQuery(
    "update Service set name=:n, status=:s where id=:i");

  q.setParameter("n", "Updated Service");
  q.setParameter("s", "Completed");
  q.setParameter("i", 1);

  int result = q.executeUpdate();
  tx.commit();

  System.out.println("Updated: " + result);

  session.close();
 }
}