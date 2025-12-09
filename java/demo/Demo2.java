package demo;

import java.util.List;

import dao.EmployeeDao;
import entity.EmployeeEntity;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			EmployeeDao dao=new EmployeeDao();
			//EmployeeEntity em=new EmployeeEntity();
			List<EmployeeEntity> l1;
		//	l1 = dao.getEmployeesNativeQuery();//by using native query
		//	l1 = dao.getEmployee(em); it is not using by native query
	//	 l1=dao.getEmployeeById("S01");
			l1=dao.getEmployeeByFname("Aria");
		 System.out.println(l1);
			l1.forEach(System.out::println);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
	}

}
