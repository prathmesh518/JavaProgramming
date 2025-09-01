package VariablesDatatypes;

public class Employee {

	int eid;
	String  ename;
	int sal;
	
	Employee(int eid ,String ename,int sal){
		this.eid=eid;
		this.ename=ename;
		this.sal=sal;
	}
	
	public void print() {
		
		System.out.println(" the id of employee :"+eid);
		System.out.println(" the name of employee :"+ ename);
		System.out.println(" the salary of employee :"+sal);
		
	}
}
