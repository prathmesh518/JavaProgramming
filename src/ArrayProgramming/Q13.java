package ArrayProgramming;

import java.util.Scanner;

public class Q13 {

	public static void main(String[] args) {
		// 14.Print the oCCUrAnCe oF 2nd index in given ArrAy?
 
		Scanner s=new Scanner(System.in);
		System.out.println("enter the 1st array size :");
		int size1=s.nextInt();
		int arr1[]=new int[size1];
		System.out.println("enter the element in array :");
		for(int i=0;i<arr1.length;i++) {
			arr1[i]=s.nextInt();
		}
		 boolean flag= true;
		 for(int i=0;i<arr1.length;i++) {
			 int count=0;
			 for(int j=0;j<arr1.length;j++) {
				if(arr1[i]==arr1[j]) {
					count++;
				}
			 if(count==2) {
				 flag=false;
			 }
			 }
			 if(flag==false) {
				 System.out.println(i);
		 }
		
		 }
	}

}
