package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.AdhaarCard;
import com.entities.Customer;

public class InsertRecord {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Customer.class);
		cfg.addAnnotatedClass(AdhaarCard.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		AdhaarCard card = new AdhaarCard();
		card.setAdhaarNo(123456);
		card.setAddress("Chinchwad , Pune");
		ss.persist(card);

		Customer c = new Customer();
		c.setcName("Rachel");
		c.setAge(23);
		c.setGender("Female");
		c.setaCard(card);

		ss.persist(c);
		ss.close();

		System.out.println("Data Inserted..!");
	}

}
