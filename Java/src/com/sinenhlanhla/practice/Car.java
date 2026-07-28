package com.sinenhlanhla.practice;

public class Car implements Comparable<Car>{
    private String name;
    private int id;
    private double salary;
    public Car(String name, int id, double salary) {
    	this.name = name;
    	this.id = id;
    	this.salary = salary;
    }
    
    public int compareTo(Car obj) {
    	return id - obj.id;
    }
}
