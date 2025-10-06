package com.demo.java.Hibernate.Learning;

import com.demo.java.Hibernate.Learning.Entity.Student;
import com.demo.java.Hibernate.Learning.Util.HibernateUtil;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello");

        Student student=new Student();
        student.setStudentName("Rahul Das");
        student.setCollege("IIT RCC");
        student.setFatherName("bidyut das");
        student.setActive(true);
        student.setAbout("Engineer");

        SessionFactory sessionFactory= HibernateUtil.getSessionFactory();
        //System.out.println(sessionFactory);
        Session session=sessionFactory.openSession();
        Transaction transaction=null;
        try {
            transaction=session.beginTransaction();
            session.persist(student);
            System.out.println("success");
            transaction.commit();
        } catch (Exception e) {
            //throw new RuntimeException(e);
            if (transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
        finally {
            session.close();
        }
    }
}
