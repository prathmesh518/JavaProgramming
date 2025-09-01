package ArrayProgramming;

import java.util.Scanner;

public class Q2 {

	public static void main(String[] args) {
		// . Check the User enterd A nUmber is mAtChed in given array
//		CoUnt mAtChing elemrnts in given ArrAy? 
       Scanner s=new Scanner(System.in);
       int arr[]= {10,20,30,40,20,50,60,20,70,80,90,20,100};
       System.out.println("enter to check no is present in array");
       int input=s.nextInt();
       int sg=0;
       int count=0;
       for(int i=0;i<arr.length;i++) {
    	   if(input==arr[i]) {
    		 sg=1;
    		 count++;
    		 
    	   }
       }
       if(sg==1) {
    	   System.out.println(input+" is match");
       }else {
    	   System.out.println(input+" is not match");
       }
       System.out.println("count of  "+input+" is = "+count);
	}

}
