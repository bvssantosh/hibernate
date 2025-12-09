package demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import entity.MinisterEntity;

public class HQLDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session=null;
		Session session1=null;
		try {
		SessionFactory sessionfactory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		session=sessionfactory.openSession();
		Transaction tr= session.beginTransaction();
		Query<MinisterEntity> q1=session.createQuery("From MinisterEntity");
		Query<MinisterEntity> q2=session.createQuery("From MinisterEntity where name=:name");
		List<MinisterEntity> l1=q1.list();
		l1.forEach((x)->{System.out.println(x.getId()+" "+x.getName());});
		q2.setParameter("name","Siddiramayay");
		l1=q2.list();
		l1.forEach((x)->{System.out.println(x.getId()+" "+x.getName());});
		Query<MinisterEntity> q3=session.getNamedQuery("minister.q1");
		l1=q3.list();
		l1.forEach((x)->{System.out.println(x.getId()+" "+x.getName());});
		tr.commit();
		System.out.println("transaction successful");
		
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
	}
//write a named query for any entity u want ehich contain sum operations,groupby class,like,between and in operators which contaoins joins of more than one entity 4, which contains projection
}
