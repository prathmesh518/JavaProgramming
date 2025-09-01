package VariablesDatatypes;

public class Q1 {

	public static void main(String[] args) {
		// WAP to store and display details of employee eid,ename, sal 
		 Employee e=new Employee(1,"prathya",12000);
		 
		 e.print();
 
		 System.out.println("-----------------------------");
//		 2.WAP to store and display details of a person name, gender(m/f), age 
		 Person p=new Person("shreya","male",22);
		 p.print();
		 
		 
//		 3.person with bank balance of 2500 , deposits 300 withdraws 200, store all these and display the final balance and transactions 
		 
		 System.out.println("--------------------------------");
		 int a=2500;
		 a=a+300;
		 a=a-200;
		 
		  System.out.println("Final balance :"+a);
		 
		 
//		  4.kalki has 500 rs with him, he went to cinema where ticket price is 250, in interval he taken  chips of 120 rs, store given datas  display final result.
		  System.out.println("--------------------------------");
		  int kalki=500;
		  kalki-=250;
		  kalki-=120;
		   System.out.println(kalki);
		   
		   
//		   5.WAP to find total marks obtained and percentage of student along with his details,
		   System.out.println("--------------------------------");
		    int phy=100;
		    int math=100;
		    int geo=65;
		    int part=phy+math+geo;
		    double per=(part/3);
		    
		    System.out.println("persentage :"+per+"%");
		    System.out.println(part);
	}

}
