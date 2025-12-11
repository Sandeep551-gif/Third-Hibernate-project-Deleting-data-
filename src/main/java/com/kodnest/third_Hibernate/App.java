package com.kodnest.third_Hibernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	// Deleting the Data from hibernate
    	// Hibernate Steps
    	
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	// these above 2 lines can be written as below
    	
    	
    	// Step1 and 2 completed
//    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	SessionFactory factory = configuration.buildSessionFactory();
    	// Step 3
    	Session session = factory.openSession();
    	
    	// Step 4
    	Transaction transaction = session.beginTransaction();
    	
    	//step 5
    	//check whether data is present in the DB if present then delete
    	Student obj = session.get(Student.class, 1);
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Student deleted Successfully");
    	}
    	else {
    		System.out.println("Student does not Exist");
    	}
    	
    	transaction.commit();
    	
    	// Step 6
    	session.close();
    	
    	// Step 7
    	factory.close();
    	
    }
}

