package com.itvedant.emp.model;

// pojo - plain old java object / model class
public class Employee {

	public int id,salary;
	public String name;
    public 	String dept;
	
	public Employee() {}
	
	public Employee(int id, int salary, String name, String dept) {
		super();
		this.id = id;
		this.salary = salary;
		this.name = name;
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", salary=" + salary + ", name=" + name + ", dept=" + dept +"]";
	}
	
	
	
}