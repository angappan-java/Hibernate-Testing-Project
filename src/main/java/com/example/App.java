package com.example;

import java.util.LinkedHashSet;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hibernate CRUD Opertaion....");
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
        Session session=factory.openSession();
        Transaction tx=session.beginTransaction(); 
        
        //transient state
        Test te=new Test();
        te.setName("angappan");
        te.setEmail("angappan@gmail.com");
        te.setAge(26);
        te.setPhonenumber("8098747257");
        
        Test te0=new Test();
        te0.setName("Vijit=yalakshmi");
        te0.setEmail("viji@gmail.com");
        te0.setAge(45);
        te0.setPhonenumber("8098762581");
        
        //session.persist(te);
        Test te1=new Test();
        te1.setName("akash");
        te1.setEmail("akash@gmail.com");
        te1.setAge(25);
        te1.setPhonenumber("8098747261");
        
        Test te2=new Test();
        te2.setName("kishore");
        te2.setEmail("kishore@gmail.com");
        te2.setAge(22);
        te2.setPhonenumber("8098747258");
        
        Test te3=new Test();
        te3.setName("bharath");
        te3.setEmail("bharath@gmail.com");
        te3.setAge(26);
        te3.setPhonenumber("8098747259");
        
        Test te4=new Test();
        te4.setName("balaji");
        te4.setEmail("balaji@gmail.com");
        te4.setAge(25);
        te4.setPhonenumber("8098747260");
        
//        //persist state
        LinkedHashSet<Test> se=new LinkedHashSet<Test>();
        se.add(te);
        se.add(te0);
        se.add(te1);
        se.add(te2);
        se.add(te3);
        se.add(te4);
         //save process
       for(Object ob:se) {
        session.persist(ob);
        }
       //update process
        Test t=session.get(Test.class,2);
        t.setName("vijiyalakshmi");
        session.merge(t);
        System.out.println("Recorded Updated SuccessFully....");
       
        //get all detail process
        List<Test> list =
                session.createQuery("from Test", Test.class)
                       .getResultList();
        for(Object li:list) {
        System.out.println(li);
        }
        
        //getby id process
        Test t1=session.get(Test.class,5);
        System.out.println(t1);
        
        //remove process
        Test t2=session.get(Test.class,4);
        session.remove(t2);
        System.out.println("This Id Removed For Database");
       tx.commit();
        //System.out.println("Recorded Insert SuccessFully....");
        session.close();
        System.out.println("Hibernate Work Is Done");
    }
}
