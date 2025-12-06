package com.itvedant.emp.test;

import java.util.List;
import java.util.Scanner;

import com.itvedant.emp.dao.EmployeeDao;
import com.itvedant.emp.daoimpl.EmployeeDaoImpl;
import com.itvedant.emp.model.Employee;

public class EmployeeTest {

	public static void main(String[] args) {
		EmployeeDao dao= new EmployeeDaoImpl();
		
		try (Scanner sc = new Scanner(System.in)) {
			while(true) {
				System.out.println("Enter your choice:");
				System.out.println("1. Add Emp");
				System.out.println("2. Update emp");
				System.out.println("3. Delete emp");
				System.out.println("4. View All emp");
				System.out.println("5. Get emp by id");
				System.out.println("6. exit");
				
				int choice = sc.nextInt();
				String n,d;
				int s, i;
				Employee e;
				boolean response;
				
				switch(choice) {
				case 1: 
					System.out.println("Enter name, dept, salary ");
					n = sc.next();
					d= sc.next();
					s = sc.nextInt();
					e = new Employee (0, s,n, d);
					boolean res = dao.addEmployee(e);
					if(res) System.out.println("Emp added");
					else  System.out.println("Sry");
				break;
				
				case 2: 
					System.out.println("Enter the emp Id");
					i = sc.nextInt();
					e = dao.getEmployeeById(i);
					
					System.out.println("Enter name, dept and salary");
					n = sc.next();
					d= sc.next();
					s = sc.nextInt();
					e = new Employee (i, s,n, d);
					 response = dao.updateEmployee(e);
					if(response) System.out.println("Emp updated");
					else  System.out.println("Sry");
				break;
				
				
				case 3 :
					System.out.println("Enter the emp id");
					i = sc.nextInt();
					e = dao.getEmployeeById(i);
					response = dao.deleteEmployee(e); 
					
					if(response) System.out.println("Emp deleted");
					else  System.out.println("Sry");
				break;
				
				case 4:
					List<Employee> list = dao.getAllEmployee();
					System.out.println("List of all available employees");
					if(list == null || list.isEmpty()) {
						System.out.println("No Employees Available");
					}else {
						for(Employee emp: list) {
							System.out.println(emp);
						}
					}
					break;
					
				case 5:
	                System.out.println("Enter Employee ID:");
	                i = sc.nextInt();

	                e = dao.getEmployeeById(i);
	                if (e != null)
	                    System.out.println(e);
	                else
	                    System.out.println("Employee Not Found.");

	                break;
					
					
				case 6:
					System.out.println("thank you");
					System.exit(0);
					
					
				default :
					System.out.println("plz enter valid choice");
					
				}
				}
			
		}
	}
} 