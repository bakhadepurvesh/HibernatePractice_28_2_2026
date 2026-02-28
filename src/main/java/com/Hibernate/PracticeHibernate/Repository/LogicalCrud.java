package com.Hibernate.PracticeHibernate.Repository;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Hibernate.PracticeHibernate.entity.Employee;
import com.Hibernate.PracticeHibernate.utility.HibernateUtility;

public class LogicalCrud {
	
	
	public void printData() {
		
		// single data insert
		
		Employee emp1 = new Employee();
		emp1.setName("sham");
		emp1.setSalary(3000);
		emp1.setDeparmentname("Science");
		
		
	/// multiple data insert
	
//		Employee emp2 = new Employee();
//		emp2.setName("Om");
//		emp2.setSalary(5000);
//		emp2.setDeparmentname("English");
//		
//		Employee emp3 = new Employee();
//		emp3.setName("Vinay");
//		emp3.setSalary(6000);
//		emp3.setDeparmentname("Electric");
		
//		ArrayList<Employee> list = new ArrayList<>();
//		list.add(emp1);
//		list.add(emp2);
//		list.add(emp3);
		
	SessionFactory fs =HibernateUtility.getSessionFactory();
		  
	Session sc = fs.openSession();
	
	Transaction tran = sc.beginTransaction();
	
//	for(Employee employee : list) {
//		sc.persist(employee);
//	}
	
//    save single data
//	sc.persist(emp1);
	
// find the single data
//      Employee findemp1 = sc.find(Employee.class,1);
//	  System.out.println(findemp1.toString());
	
//	find the multiple data
//	    List<Employee> findAllEmployee =sc.createNativeQuery("select * from employee", Employee.class)
//	    .getResultList();
//      
//	    System.out.println(findAllEmployee.toString());
	
//	  delete Employee 
//	  Employee employee =sc.find(Employee.class, 6);
//	  sc.remove(employee);
	
//	update data
	
//	  Employee emp = sc.find(Employee.class,1);
//	  emp.setName("vishanu");
//	  emp.setSalary(5500);
	
	tran.commit();
	
    sc.close();
	
	
		
	}
	

}
