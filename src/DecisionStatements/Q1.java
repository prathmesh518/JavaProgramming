package DecisionStatements;

public class Q1 {

	public static void main(String[] args) {
		System.out.println("--------------------------------------Q1");
		// .Q1 WAP to print "hi" if given number is greater then 10
		
		int a=11;
		if (a>10) {
			System.out.println("hi");
		}
		 
		
		System.out.println("--------------------------------------Q2");
//		2. WAP to print "hi" if given number is gretaer than 10 else print "bye" 
		  if (a>10) {
			  System.out.println("hi");
		  }else {
			  System.out.println("bye");
		  }

		  
			System.out.println("--------------------------------------Q3");
//		  3. WAP to check given number is even or odd using if-else
		  if(a%2==0) {
			  System.out.println("even");
		  }else {
			  System.out.println("odd");
		  }
		  
		  
			System.out.println("--------------------------------------Q4");
//		  4. WAP to find the largest of 2 numbers using if-else 
		  int b=12;
		  if(a>b) {
			  System.out.println("a is greater than b");
		  }else {
			  System.out.println("b is greater than a");
		  }
		  
		  
			System.out.println("--------------------------------------Q5");
//			5. WAP to find the citizen is eligible to vote or not using if-else 
			int age=25;
			if(age>=18) {
				 System.out.println("eligible to vote ");
			}else {
				 System.out.println("note eligible to vote ");
			}
			
			
			System.out.println("--------------------------------------Q6");
//			6. WAP to check where the given number is divisible by both 3 and 5 or not using if-else 
			int c=15;
			if(c%3==0&&c%5==0) {
		
				System.out.println("number is divisible by both 3 and 5");
			}else {
				 System.out.println("number is not divisible by both 3 and 5");
			}
			
			
			System.out.println("--------------------------------------Q7");
//			7. WAP to check where the given number is in the range[10-20] 

			if(a<=20&&a>=10) {
				 System.out.println("given number is in the range[10-20]");
			}else {
				 System.out.println("given number is not in the range[10-20]");
			}
			
			
			System.out.println("--------------------------------------Q8");
//			8. WAP to print "hi" if number is greater then 10, "hello" if the number is even and less then 10, "bye" if no condition is satisfied
			if(b>10) {
				 System.out.println("hi");
			}else if(b<10){
				System.out.println("bye");
			}else {
				System.out.println(" no condition is satisfied");
			}
			
			
			System.out.println("--------------------------------------Q9");
//			9. WAP to find the largest of 3 numbers  using if-else ladder 
			if(a>b) {
				if(a>c) {
					System.out.println("a is greater then b & c");
				}else {
					System.out.println("c is greater then b & a");
				}
			}else if(b>c) {
				System.out.println("b is greater then a & c");
			}else {
				System.out.println("c is greater then b & a");
			}
			
			
			
			System.out.println("--------------------------------------Q10");
//			10. WAP to find even or odd using switch case 
			switch(a%2) {
			case 0:
				 System.out.println("even");
			     break;
			default:
				 System.out.println("odd");
				 break;
				}
			
			
			
			System.out.println("--------------------------------------Q11");
//			11. WAP to check the given character is vowel or not using switch case.
			char ch='a';
			switch(ch) {
			case 'a','e','i','o','u':
				System.out.println(ch+"this charactor is vowel ");
			    break;
			default:
				System.out.println(ch+"this charactor is vowel ");
			}
			
			
			
			System.out.println("--------------------------------------Q12");
//			12. WAP to perform calculator operation base on the switch case
			 char cha='&';
			 switch(cha) {
			 case '+':{
			     int add=a+b;
				 System.out.println("addition of a and b :"+add);
			     break;
			 }case '-':{
			     int sub=a-b;
				 System.out.println("substraction of a and b :"+sub);
			     break;
			 }case '*':{
			     int mul=a*b;
				 System.out.println("multiplication of a and b :"+mul);
			     break;
			 }case '/':{
			     int div=a/b;
				 System.out.println("division of a and b :"+div);
			     break;
			 }case '%':{
			     int rem=a%b;
				 System.out.println("reminder of a and b :"+rem);
			     break;
			 }
			default:{
				 System.out.println("ente valied operater form this + - / * %");
				 break;
			}
			 }
			 
			 
			 
				System.out.println("--------------------------------------Q13");
//				13. take a character and store it in an variable 
//				a. is it an alphabet? 
//				 I. is it lowercase? 
//				  i.is it an vowel? yes"lowercase vowel": No"lowercase consonant 
//				 II. is it uppercase? 
//				  i.is it an vowel? yes"uppercase vowel": no"uppercase consonant 
//				 b.is it a digit? yes"digit" 
//				 c.is it space? yes"space" 
//				 d. if none of above satisfied "special character"
				if(ch>='A'&&ch<='Z'||ch>='a'&&ch<='z'){
					switch(ch){
						case 'a','A','e','E','i','I','o','O','u','U':
							System.out.println(ch+" is vowels");
						    break;
						default:
							System.out.println(ch+" is consonent");
					}
				}else if(ch>='0'&&ch<='9'){
					System.out.println(ch+" is digit");
				}else{
					System.out.println(ch+" is special charactor");
				}
				
	
				
				System.out.println("--------------------------------------Q14");
//				14. WAP to check the given year is leap year or not
				  
				
				
				System.out.println("--------------------------------------Q15");
//				15. WAP to design grading system of a Student
				
				
	}

}
