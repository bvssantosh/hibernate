package dao;
 
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
 
import entity.EmployeeEntity;
import entity.EmployeeSalary;
import entity.SalaryEntity;
import jakarta.persistence.criteria.CriteriaQuery;
 
public class EmployeeDao {
	Session session = null;
 
	public EmployeeDao() throws Exception {
		super();
//		Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
//		configuration.addAnnotatedClass(model.EmployeeModel.class);
//		SessionFactory sessionfactory = configuration.buildSessionFactory();
		SessionFactory sessionfactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		session = sessionfactory.openSession();
	}
	
	public void addEmployee(EmployeeEntity em) throws Exception{
		Transaction ts = session.beginTransaction();
		session.persist(em);
		ts.commit();
	}
	
	public void deleteEmployee(EmployeeEntity em) throws Exception{
		Transaction ts = session.beginTransaction();
		session.delete(em);
		System.out.println("deleted successfully");
		ts.commit();
	}
	
	public void updateEmployee(EmployeeEntity em) throws Exception{
		Transaction ts = session.beginTransaction();
		session.merge(em);
		ts.commit();
	}
	
	public List<EmployeeEntity> getEmployee(EmployeeEntity em) throws Exception{
		Transaction ts = session.beginTransaction();
		Query q1 = session.createQuery("From EmployeeEntity");
		List<EmployeeEntity> l1=q1.list();
		ts.commit();
		return l1;
		
	}
	public List<EmployeeEntity> getEmployeesNativeQuery() throws Exception{
		Transaction ts = session.beginTransaction();
		Query q1=session.createNativeQuery("select * from Employee1",EmployeeEntity.class);
		List<EmployeeEntity> l1=q1.getResultList();
		ts.commit();
		return l1;
		
	}
	
	public List<EmployeeEntity> getEmployeeById(String eid1) throws Exception{
		Transaction ts = session.beginTransaction();
		Query q1 = session.createQuery("From EmployeeEntity where eid=:eid");
		q1.setParameter("eid", eid1);
		List<EmployeeEntity> l1=q1.list();
		ts.commit();
		return l1;
		
	}
	public List<EmployeeEntity> getEmployeeByFname(String fname1) throws Exception{
		Transaction ts = session.beginTransaction();
		Query q1=session.createQuery("From EmployeeEntity where fname=:fname");
		q1.setParameter("fname", fname1);
		List<EmployeeEntity> l1=q1.list();
		ts.commit();
		return l1;

	}
	
	
	
	public List<EmployeeEntity> criteria(String fname1) throws Exception{
		Transaction ts = session.beginTransaction();
		CriteriaQuery<EmployeeEntity> cr=session.getCriteriaBuilder().createQuery(EmployeeEntity.class);
		Query q1=session.createQuery("From EmployeeEntity where fname=:fname");
		q1.setParameter("fname", fname1);
		List<EmployeeEntity> l1=q1.list();
		ts.commit();
		return l1;

	}
	
	public void addEmployeeSalary(SalaryEntity em) throws Exception{
		Transaction ts = session.beginTransaction();
		session.persist(em);
		ts.commit();
	}
	public List<EmployeeSalary> getEmployeeSalary() throws Exception{
		Transaction ts = session.beginTransaction();
		Query q1=session.createQuery("From EmployeeSalary");
		
		List<EmployeeSalary> l1=q1.list();
		ts.commit();
		return l1;

	}
	
	public void addEmployeeSalary(EmployeeSalary em) throws Exception{
		Transaction ts = session.beginTransaction();
		session.persist(em);
		ts.commit();
	}
	
	
}