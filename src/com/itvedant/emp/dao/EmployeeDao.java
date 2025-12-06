package com.itvedant.emp.dao;

import java.util.List;

import com.itvedant.emp.model.Employee;


public interface EmployeeDao {

	boolean addEmployee(Employee e);
	boolean updateEmployee(Employee e);
	boolean deleteEmployee(Employee e);
	List<Employee> getAllEmployee();
	Employee getEmployeeById(int id);
}