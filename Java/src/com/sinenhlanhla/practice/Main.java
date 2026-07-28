package com.sinenhlanhla.practice;

public class Main {
	public static void main(String[] args) {
//		int number1 = 1;
//		int number2 =1;
//		String address = "ATBDKJNDKNDS";
		
//	System.out.println(number1 == number2);
	Employee e1 = new Employee("Sne",10,2000);
	Employee e2 = new Employee("Sne",100,2000);
	Employee e3 = new Employee("Snenhlanhla",100,2000);
	Car car1 = new Car("Snenhlanhla",100,2000);
	Car car2 = new Car("Snenhlanhla",1020,2000);

	
//	System.out.println(e2.equals(e1));
//	System.out.println(e2.hashCode());
//	System.out.println(e1.hashCode());
//		System.out.println(car1.compareTo(car2));

	if(e1.hashCode() == e2.hashCode()) {
		System.out.println(e1.equals(e3));
		}else {
			System.out.print("Not equal");
		}
	}

		

}
