package com.kodnest.FourthHibernate;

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
        
        System.out.println("Enter id to update");
        
        Student s1 = session.get(Student.class, sc.nextInt());
        if(s1!=null) {
        	System.out.println("Enter new name:");
        	s1.setName(sc.next());
        	System.out.println("Enter new email");
        	s1.setEmail(sc.next());
        	session.merge(s1);
        	System.out.println("Update successful");
        } else {
        	System.out.println("Id is not present");
        }
        transaction.commit();
        session.close();
        factory.close();
        sc.close();
    }
}
