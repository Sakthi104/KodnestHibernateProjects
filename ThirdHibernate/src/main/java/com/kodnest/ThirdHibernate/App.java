package com.kodnest.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        System.out.println("Enter id to delete");
        Student s1 = session.get(Student.class, sc.nextInt());
        if(s1 != null) {
        	session.delete(s1);
        	System.out.println("Deleted successfully");
        }else {
        	System.out.println("Id not present");
        }
        transaction.commit();
        session.close();
        factory.close();
        sc.close();
    }
}
