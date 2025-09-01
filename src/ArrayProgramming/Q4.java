package ArrayProgramming;

import java.util.Scanner;

public class Q4 {

	public static void main(String[] args) {
		// .CheCk the how mAny even nUmbers And odd nUmbers given ArrAy ? 
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=s.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++) {
			arr[i]=s.nextInt();
		}
		int even=0;
		int odd=0;
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]%2==0) {
				 even++;
			 }else {
				 odd++;
			 }
			
		 }
		 System.out.println("no of even element in array is = "+even);
		 System.out.println("no of odd element in array is = "+odd);
	}

}
