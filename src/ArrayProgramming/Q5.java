package ArrayProgramming;

import java.util.Scanner;

public class Q5 {

	public static void main(String[] args) {
		//  Find the even index sum oF An ArrAy  ? 
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=s.nextInt();
		int arr[]=new int[size];
		System.out.println("enter element in array of size :");
		for(int i=0;i<arr.length;i++) {
			arr[i]=s.nextInt();
		}
		int add=0;
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]%2==0) {
				 add+=arr[i];
			 }
		 } 
		 System.out.println("sum of even number = "+add);
		 
	}

}
