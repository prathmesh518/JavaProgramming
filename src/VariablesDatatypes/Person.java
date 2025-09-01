package VariablesDatatypes;

public class Person {

	String name;
	String gender;
	int age;
	Person(String name, String gender, int age) {
		this.name = name;
		this.gender = gender;
		this.age = age;
	}
	
public void print() {
		
		System.out.println(" the id of employee :"+name);
		System.out.println(" the name of employee :"+ gender);
		System.out.println(" the salary of employee :"+age);
		
	}
}
