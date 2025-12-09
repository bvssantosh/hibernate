package demo;

import java.util.*;

import dao.EmployeeDao;
import entity.EmployeeEntity;
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			EmployeeDao dao=new EmployeeDao();
			EmployeeEntity ee=new EmployeeEntity();
			ee.setEid("S01");
			
			
			
//			entity.setEid("S01");
//			entity.setFname("Aria");
//			entity.setLname("Mendon");
//			entity.setDob(new Date());
			//dao.addEmployee(entity);
			//System.out.println("Employee Added");
			dao.deleteEmployee(ee);
			
		}catch(Exception e) {
			System.out.println();
		}

	}

}
