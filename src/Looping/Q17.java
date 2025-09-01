package Looping;

import java.util.Scanner;

public class Q17 {

	public static void main(String[] args) {
		System.out.println("-----------------------------------------------------------------------Q17");
//		17. Design a program using do while loop 
//		o/p: do you want to continue press y for yes and n for no ->if y pressed 
//		repeat same statement  ->if n pressed it should terminate loop 
//		Scanner s=new Scanner(System.in);
//		char ch;
//		do {
//			System.out.println(" do you want to continue press y for yes and n for no :");
//			 ch=s.next().charAt(0); 
//		}while(ch =='y');
//
//		System.out.println("it should terminate loop");
		
		
		
		System.out.println("-----------------------------------------------------------------------Q16");
//		16. WAP to print the sum of the squares of the each digit from given number 
		
		
		
		System.out.println("-----------------------------------------------------------------------Q15");
//		15. WAP to find a given number is prime or not 
		int a=3;
		int count=0;
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println(a+" number is prime");
		}else {
			System.out.println(a+" number is not prime");
		}
		
		
		
		System.out.println("-----------------------------------------------------------------------Q14");
//		14. WAP to find factorial of a number 
		int fact=1;
		for(int i=1;i<=a;i++) {
			fact*=i;
		}
		System.out.println(fact);
		
		
		
		System.out.println("-----------------------------------------------------------------------Q13");
//		13. WAP to find x^n 
		int mul=1;
		for(int i=1;i<=a;i++) {
			mul*=a;
		}
		System.out.println("the value of x^n is :"+mul);
		
		
		
		
		System.out.println("-----------------------------------------------------------------------Q12");
////		12. WAP to print count of even and odd digits seperately 
		int even=0;
		int odd=0;
		int num5=123456789;
		
		while(num5!=0) {
			int rem4=num5%10;
			if(rem4%2==0) {
				even++;
			}else {
				odd++;
			}
		num5/=10;
		}
		System.out.println("sum of even digite in num4 :"+even);
		System.out.println("sum of odd digite in num4 :"+odd);
		
		
		
		System.out.println("-----------------------------------------------------------------------Q11");
//		11. WAP to print sum of even and odd digits in a given number seperately 
		
		int num4=123456789;
		int even1=0;
		int odd1=0;
     	while(num4!=0) {
     		int rem3=num4%10;
     	
			if(rem3%2==0) {
				even1+=rem3;
			}else {
				odd1+=rem3;
		}
		 num4/=10;
		}
		System.out.println("sum of even digite in num4 :"+even1);
		System.out.println("sum of odd digite in num4 :"+odd1);
		
		

		
		
		System.out.println("-----------------------------------------------------------------------Q10");
//		10. WAP to print sum of digits in a given number 

		
		int num3=12345;
		int add6=0;
		while(num3!=0) {
			int rem2=num3%10;
			add6+=rem2;
			num3/=10;
		}
		System.out.println(add6);
		
		
		System.out.println("-----------------------------------------------------------------------Q9");
//		9. WAP to extract the digits one by one from the given number from the last 

		int num2=12345;
		while(num2!=0) {
			int rem1=num2%10;
			System.out.println(rem1);
			num2/=10;
		}
		
		
		
		System.out.println("-----------------------------------------------------------------------Q8");
//		8. WAP to count the number of digits in a given number 

		int num1=12345;
		int count1=0;
		while(num1!=0) {
			int rem =num1%10;
			count1++;
			num1/=10;
		}
		System.out.println("count of digite in number :"+count1);
		
		System.out.println("-----------------------------------------------------------------------Q7");
//		 "7. WAP to check whether the given number is perfect or not \r\n"+ "[number is said to be perfect if sum of divisors of that number is equal to number itself] \r\n"
//		+ "ex:6 ==> 1+2+3=6 ");
		 
		int num=6;
		int add5=0;
		for(int i=1;i<num;i++) {
			if(num%i==0) {
				add5+=i;
			}
		}
		System.out.println(add5);
		
		if(add5==num) {
			System.out.println(num+" is perfect number");
		}else {
			System.out.println(num+" is not perfect number");
		}
		
		
		
		System.out.println("-----------------------------------------------------------------------Q6");
//				 "6. WAP to find the sum of squares of numbers from 1 to 5 \r\n"
		int add4=0;
		for(int i=1;i<=5;i++) {
			int square=i*i;
			add4+=square;
		}
		System.out.println("sum of square of number :"+add4);
		

		
		
	
		System.out.println("-----------------------------------------------------------------------Q5");
//		5. WAP to find the numbers which are divisble by 3 and 5 from 1 to 50 
		for(int i=1;i<=50;i++) {
			if(i%3==0 && i%5==0) {
				System.out.println("divisble by 3 :"+i);
			}
		}
		
		
		
		System.out.println("-----------------------------------------------------------------------Q4");
//		4. WAP to print sum of even and odd numbers seperately from 1 to 10 
		int add2=0;
		int add3=0;
		for(int i=1;i<=10;i++) {
			if(i%2==0) {
				add2+=i;
			}else {
				add3+=i;
			}
		}
		 System.out.println("sum of even number :"+ add2);
		 System.out.println("sum of odd number :"+ add3);
		
		
		
		System.out.println("-----------------------------------------------------------------------Q3");
//		3. WAP to print sum of numbers from range 1 to 5 
		int sum=0;
		 for(int i=1;i<=5;i++) {
			 sum+=i;
		 }
		 
		 System.out.println("sum of number "+ sum);
		
		
		System.out.println("-----------------------------------------------------------------------Q2");
//		2. WAP to print even numbers and odd numbers seperately from 1 to 10
		
		for(int i=1;i<=10;i++) {
			if(i%2==0) {
				System.out.println("even "+ i);
			}
			if(1%2!=0) {
				System.out.println("odd "+ i);
			}
			
		}
		
		
		
		System.out.println("-----------------------------------------------------------------------Q1");
//		1. WAP to print the numbers from 1 to 5
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
	
	
}
