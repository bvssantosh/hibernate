package demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import entity.MinisterEntity;



public class Level1CacheDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session=null;
		Session session1=null;
		try {
		SessionFactory sessionfactory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		session=sessionfactory.openSession();
		Transaction tr= session.beginTransaction();
		MinisterEntity m1=session.get(MinisterEntity.class, "1");
		System.out.println("id is"+m1.getId()+"name is"+m1.getName());
		MinisterEntity m2=session.get(MinisterEntity.class, "1");
		System.out.println("id is"+m2.getId()+"name is"+m2.getName());
		tr.commit();
		System.out.println("transaction successful");
		
	}catch(Exception e) {
		
	}
	}
}
