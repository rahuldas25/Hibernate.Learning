package com.demo.java.Hibernate.Learning.Util;

//Session object

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//import javax.security.auth.login.Configuration;
import java.security.cert.Certificate;

public class HibernateUtil {
    private static SessionFactory sessionFactory;
    static {
        try{
            if (sessionFactory==null){
                sessionFactory=new Configuration().configure("Hibernate.cfg.xml")
                .addAnnotatedClass(Certificate.class).buildSessionFactory();
            }
        }catch (Exception e){
            throw new RuntimeException("error!  "+e.getMessage());
        }
    }
    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }
}
