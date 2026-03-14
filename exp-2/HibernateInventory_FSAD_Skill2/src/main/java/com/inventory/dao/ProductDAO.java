
package com.inventory.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

 public void saveProduct(Product product){
  Transaction tx=null;

  try(Session session = HibernateUtil.getSessionFactory().openSession()){
   tx=session.beginTransaction();
   session.persist(product);
   tx.commit();
  }
  catch(Exception e){
   if(tx!=null) tx.rollback();
   e.printStackTrace();
  }
 }

 public void updateProduct(int id,double price,int quantity){
  Transaction tx=null;

  try(Session session = HibernateUtil.getSessionFactory().openSession()){
   tx=session.beginTransaction();

   Product p=session.get(Product.class,id);
   if(p!=null){
    p.setPrice(price);
    p.setQuantity(quantity);
    session.merge(p);
   }

   tx.commit();
  }
  catch(Exception e){
   if(tx!=null) tx.rollback();
   e.printStackTrace();
  }
 }

 public void deleteProduct(int id){
  Transaction tx=null;

  try(Session session = HibernateUtil.getSessionFactory().openSession()){
   tx=session.beginTransaction();

   Product p=session.get(Product.class,id);
   if(p!=null){
    session.remove(p);
   }

   tx.commit();
  }
  catch(Exception e){
   if(tx!=null) tx.rollback();
   e.printStackTrace();
  }
 }
}
