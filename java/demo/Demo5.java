package demo;

import dao.EmployeeDao;
import entity.EmployeeSalary;
import entity.SalaryEntity;

import java.util.*;

public class Demo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			EmployeeDao dao=new EmployeeDao();
			EmployeeSalary es1=new EmployeeSalary();
			es1.setEid("A001");
			List<SalaryEntity> ob=new ArrayList<SalaryEntity>();
			SalaryEntity x=new SalaryEntity();
			x.setEid("A001");
			x.setId("1001");
			x.setMonth("june");
			x.setSalary(9000L);
			ob.add(x);
			x=new SalaryEntity();
			x.setEid("A001");
			x.setId("1002");
			x.setMonth("july");
			x.setSalary(95005L);
			ob.add(x);
			es1.setOb(ob);
			dao.addEmployeeSalary(es1);
		}catch(Exception e) {
			
		}

	}

}
