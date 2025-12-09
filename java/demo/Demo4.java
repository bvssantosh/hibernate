package demo;

import java.util.List;

import dao.EmployeeDao;
import entity.EmployeeSalary;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			EmployeeDao dao=new EmployeeDao();
			List<EmployeeSalary> es=dao.getEmployeeSalary();
			es.forEach((x)->{System.out.println(x.getEid()+" "+x.getFname()+" "+x.getOb());});
			
		}catch(Exception e) {
			e.getMessage();
		}

	}

}
