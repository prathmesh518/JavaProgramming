package Methods;

public class Q1 {
//			1. Design a method which can accept a number and gives last digit of it 
	
	public static int lastDigite(int num) {
		return num%10;
	}
	
	
//	2. Design a method which accepts the ranges and print even and odd sum  

	public static void evenOdd(int num,int num2) {
		 
		for (int i=num;i<=num2;i++) {
			if (i%2==0) {
				System.out.println(i+" is even");
			}else {
				System.out.println(i+" is odd");
			}
		}
	}
	
	
//	3. Design a method which accepts a number and returns sum of sqaures of individual digits
	
	public static void squareDigite(int num) {
		while(num!=0) {
		int res=num%10;
		int s=res*res;
		System.out.println(s);
		num/=10;
		}
	}
	
	

//	4. Design a method which accepts the number and check the given number is 
	
	
	
//	a. strong 
//	[number is said to be strong, when sum of factorials of each digit is equal to the number 
//	itself ]ex: 145==> 1!+4!+5!=145 
	
	
	public static void strongNum(int num) {
		int num1=num;
		int add=0;
		while(num1!=0) {
			int res=num1%10;
			int fact=1;
			for(int i=1;i<=res;i++) {
				fact*=i;
			}
			add+=fact;
			num1/=10;
		}
		if (add==num) {
			System.out.println(num+" is strong number");
			
		}else {
			System.out.println(num+"is strong number");
		}
		
	}
	
	
	
//	b. armstrong 
//	[number is said to be armstrong, when sum of each digit raise to the power of number of 
//	digits is equal to number itself ]ex: 153 ==> 1^3+5^3+3^3=153 
	public static void armstrong(int num) {
		int num1=num;
		int count=0;
		while(num1!=0) {
			int res=num1%10;
			count++;
			num1/=10;
		}
		
		int num2=num;
		int add=0;
		while(num2!=0) {
			int res=num2%10;
			int fact=1;
			for(int i=1;i<=count;i++) {
				fact*=res;
			}
			System.out.println(fact);
			add+=fact;
		
			num2/=10;
		}
		System.out.println(add);
		System.out.println(count);
		if (add==num) {
			System.out.println(num+" is armstrong");
		}else {
			System.out.println(num+" is not armstrong");
		}
	}
	
	
	
//	c. disarium 
//	[number is said to be disarium, when sum of each digit raise to their respective positions 
//	is equal to number itself ]ex: 175==> 1^1+7^2+5^3=175  
	
	
	public static void disarium(int num) {
		int num1=num;
		int count=0;
		while(num1!=0) {
			int res=num1%10;
			count++;
			num1/=10;
		}
		
		int num2=num;
		int add=0;
		while(num2!=0) {
			int res=num2%10;
			int fact=1;
			for(int i=1;i<=count;i++) {
				fact*=res;
			}
			System.out.println(fact);
			add+=fact;
		
			num2/=10;
			count--;
		}
		System.out.println(add);
		System.out.println(count);
		if (add==num) {
			System.out.println(num+" is disarium");
		}else {
			System.out.println(num+" is not disarium");
		}
	}
	
	
//	d. prime 
//	[number is said to prime, when it is divisible by 1 and by itself] ex: 2, 3, 5, 7, 11 etc 
	 public static void primeNum(int num) {
		 int count =0;
		 for(int i=1;i<=num;i++) {
			 if (num%i==0) {
				 count++;
			 }
		 }
		 if (count==2) {
			  System.out.println(num+" is prime number");
		 }else {
			 System.out.println(num+" is not prime number");
		 }
	
	 }
	
	
	 
	 
//		e. perfect 
//		[number is said to be perfect, when sum of divisors of that number is equal to number 
//		itself] ex: 6 ==> 1+2+3=6 
	 
	 
	 public static void perfectNum(int num) {
		 int add=0;
		 for (int i=1;i<=num/2;i++) {
			 if(num%i==0) {   
				 add+=i;
			 } 
		 }
		 if(add==num) {
			 System.out.println(num+" is prefect number");
		 }else {
			 System.out.println(num+" is not perfect number");
		 }
	 }
	 
	 
	 
//	 5. Design a recursive method which should accept range and print the data without using loop
	 
	 
	 public static void recursive(int num,int num1) {
		 
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("----------------------------------------Q1");
		System.out.println(lastDigite(1234));
		
		System.out.println("----------------------------------------Q2");
		evenOdd(1,10);
		
		
		System.out.println("----------------------------------------Q3");
		squareDigite(1234);
		
		
		System.out.println("----------------------------------------Qa");
		strongNum(145);
		
		
		System.out.println("----------------------------------------Qb");
		armstrong(1634);
		
		
		
		System.out.println("----------------------------------------Qc");
		disarium(175);
		
		

		System.out.println("----------------------------------------Qd");
		primeNum(11);
		
		
		System.out.println("----------------------------------------Qe");
		perfectNum(6);
	}

}
