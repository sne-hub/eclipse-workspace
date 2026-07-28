package com.sinenhlanhla.practice;

public class Employee {
	public String firstName;
	public int age;
	public int salary;
	
	public Employee(String firstName,int age, int salary) {
		this.firstName = firstName;
		this.age = age;
		this.salary = salary;
	}
	
	public String getFirstName(String firstName) {
		return firstName;
	}
//	@override
	
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		else if(obj instanceof Employee) {
			Employee empl = (Employee) obj;
			return this.firstName.equals(empl.firstName);
			
		}
		return false;
	}
	public int hashCode() {
		return this.firstName.length()%10;
	}
	

}
