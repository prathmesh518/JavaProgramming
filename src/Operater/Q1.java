package Operater;

public class Q1 {

	public static void main(String[] args) {
		System.out.println("------------------------------Q1");
		// 1. solve following using programs: 
//		a. 10*2-3 
//		b. 'c'/(10-7)*2 
//		c. 3%10-5*2 
//		d. 10 -(-3)*4 
		
		int a=10*2-3;
		System.out.println("ans of a :"+a);//17
		int b='c'/(10-7)*2;
		System.out.println("ans of b :"+b);//66
		int c=3%10-5*2;
		System.out.println("ans of c :"+c);//-7
		int d=10-(-3)*4;
		System.out.println("ans of d :"+d);//22
        
		
		System.out.println("------------------------------Q2");
//		2. solve the following equations: 
		int e=20;
		int f= (-10); 
		int g=e + ++f; //(20+(-9)) a=21 b=-8  ans=11
		int h=e++ - f++ + ++g;//(20-(-9)+12) ans=41
		System.out.println(g);
		System.out.println(h);
		
		System.out.println("------------------------------Q3");
//		3. solve the following : 
//			a. 10>20?10:20 //20
//			b. a=10,b=20 then a!=b?(a+b):(a-b) //a+b
		
		System.out.println(10>20?10:20);
		System.out.println(10!=20?10+20:10-20);
		
		System.out.println("------------------------------Q4");
//		4. WAP to find the largest of  
//		a. 2numbers 
//		b. 3numbers
		
		int j=20;
		int k=35;
		int l=10;
		
		System.out.println("2 largest number :"+(j>k?"j is largest with value-"+j:"k is largest with value-"+k));
		String res=(j>k?(j>l?"j is largest with value-"+j:"l is largest with value-"+l):
				(k>l?"k is larger with value-"+k:"l is largest with value-"+l));
		System.out.println(res);
		
		System.out.println("------------------------------Q5");
//		5. person having bank balance 2700, he will deposit 300, and withdraws 200 use compound assignment operator to show transaction
		 int m = 2700;
		 m+=300;
		 m-=200;
		 System.out.println(m);
		 
		 
		 System.out.println("------------------------------Q6");
//		 6. a.size:L 
//		 b.money:200 
//		 wap to find where person can buy t-shirt only if the above conditions are true using 
//		 logical AND
		 char tshirtsize ='l';
		 int tshirtmoney = 150;
		 char size='l';
		 int money=200;
		  if (tshirtsize==size&&tshirtmoney<=money) {
			  System.out.println("you can buy tshirt");
		  }else {
			  System.out.println("you cannot buy tshirt");
		  }
		  
		  System.out.println("------------------------------Q7");
//		  7. a.size:L 
//		  b.color:red 
//		  wap to find where person can buy t-shirt if any one of  the above conditions are true 
//		  using logical OR 
		     char tshirtsize1 ='l';
			 String tshirtcol = "red";
			 char size1='l';
			 String color="red";
			  if (tshirtsize1==size1&&tshirtcol.equals(color)) {
				  System.out.println("you can buy tshirt co");
			  }else {
				  System.out.println("you cannot buy tshirt co");
			  }
		  
			  System.out.println("------------------------------Q8");
			  
//			  8. WAP to check where the given number is divisible by both 3 and 5 or not.
			   int n=15;
			   if(n%3==0&&n%5==0) {
				   System.out.println(n+" is divisible by 3 and 5");
			   }else {
				   System.out.println(n+" is not divisible by 3 and 5");
			   }
			  
			   
			   System.out.println("------------------------------Q9");
			   
//			   9. assume a user bought 2 pants, the cost of pant1 is 1250 and pant2 is 1450, GST is applied for both of 12%, find total bill? 
			   
			   int pent1=1250;
			   int pent2=1450;
			   int total=pent1+pent2;
			   int gst=(pent1+pent2*12)/100;
			   int totalprice=total+gst;
			   System.out.println("gst amount is :"+gst);
			   System.out.println("total bill is :"+totalprice);
			   
			   System.out.println("------------------------------Q10");
			   
//			   10.total bill paid by user is 3000 for 2 pants, 1200 and 1400, find gst%? 
			  
			   
			   System.out.println("------------------------------Q11");
			   
//			   11. calculate area=3.14*r*r and perimeter=2*3.14*r of circle whose radius is 2.5m? 
			    double p=2.5;
			   double areaofcircle =3.14*p*p;
			   System.out.println("area of circle :"+areaofcircle);
			   double perimeterofcircle=2*3.14*p;
			   System.out.println("perimeter of circle :"+perimeterofcircle);
			   
			   
			   System.out.println("------------------------------Q12");
//			   12. calculate area =a*a and perimeter=4*a of square whose side is 4m? 
			   int q=4;
			   int areaofsquare =q*q;
			   System.out.println("area of square :"+areaofsquare);
			   double perimeterofsquare=4*q;
			   System.out.println("perimeter of square :"+perimeterofsquare);
			   
			   System.out.println("------------------------------Q13");
			   
//			   13. if amount to be withdrawn is 5400/- and atm can dipense only notes of 500/- calculate how many 500/- notes should be dispense and remaining amount cann't be dispensed 
			   int amo1=5400;
			   int amount=amo1;
			   int dispensevalue=0;
			   int count=0;
			   while( dispensevalue<amount) {
				   count++;
				   dispensevalue+=500;
				   int remamount1 =amo1- dispensevalue;
				   if(remamount1<500) {
					   break;
				   }
			   }
			   int remamount =amo1- dispensevalue;
			   System.out.println("500/-notes should dispense :"+count);
			   System.out.println("remaining amount cann't be dispensed :"+remamount);
			   
			   
			   System.out.println("------------------------------Q14");
			   
//			  14. check a given number is even or odd using conditional operator 
			   int r=12;
			   String evenorodd=r%2==0?"given number is even":"given nuber is odd";
               System.out.println(evenorodd);
               
               
               System.out.println("------------------------------Q15");
               
//               15. check where citizen is eligible to vote or not using conditional operator
               
               int age=18;
               String voteornot=age>=18?"citizen is eligible to vote ":"citizen is not eligible to vote ";
               System.out.println(voteornot);
               
               
               System.out.println("------------------------------Q16");
               
//               16. take 2 numbers , extract the last digit of both numbers, store it in different containers and add them
               
               int s=123;
               int t=347;
              int res2=s%10;
              int res1=t%10;
              int add=res2+res1;
              System.out.println("addition of 2 numbers last digit is :"+add);
	}

}
