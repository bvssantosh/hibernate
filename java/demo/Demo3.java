package demo;

import dao.EmployeeDao;
import entity.SalaryEntity;

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			EmployeeDao dao=new EmployeeDao();
			SalaryEntity se=new SalaryEntity();
//			se.setEid("S02");
//			se.setId("1");
//			se.setSalary(45000L);
//			se.setMonth("May");
//			dao.addEmployeeSalary(se);
			se.setEid("S01");
			se.setId("2");
			se.setSalary(55000L);
			se.setMonth("June");
			dao.addEmployeeSalary(se);
			System.out.println("data added successfully");
		}catch(Exception e) {
			
		}
		
		
	}

}
