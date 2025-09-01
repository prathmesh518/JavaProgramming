package ArrayProgramming;

import java.util.Scanner;

public class Q6 {

	public static void main(String[] args) {
		// Print Maximum Element Of An Array?
//		Print minimUm vAlUe oF ArrAy? 
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=s.nextInt();
		int arr[]=new int[size];
		System.out.println("enter element in array of size :");
		for(int i=0;i<arr.length;i++) {
			arr[i]=s.nextInt();
		}
         int max=0;
		 for(int i=0;i<arr.length;i++) {
			 if(max<arr[i]) {
				 max=arr[i];
			 }
		 } 
		 System.out.println("sum of max number = "+max);
	}

}
