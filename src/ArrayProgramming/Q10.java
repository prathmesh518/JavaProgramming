package ArrayProgramming;

import java.util.Scanner;

public class Q10 {

	public static void main(String[] args) {
		// 10.Print two ArrAys ZigZAg ? 
		
		@SuppressWarnings("resource")
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the 1st array size :");
		int size1=sc.nextInt();
		int arr1[]=new int[size1];
		System.out.println("enter the element in array :");
		for(int i=0;i<arr1.length;i++) {
			arr1[i]=sc.nextInt();
		}
		System.out.println("enter the 2st array size :");
		int size2=sc.nextInt();
		int arr2[]=new int[size2];
		System.out.println("enter the element in array :");
		for(int i=0;i<arr2.length;i++) {
			arr2[i]=sc.nextInt();
		}
		int arr3[]=new int[size1+size2];
		int k=0;
		int r=0;
		for(int i=0;i<arr3.length;i++) {
			if(i%2==0) {
				arr3[i]=arr1[r];
				r++;
			}else {
				arr3[i]=arr2[k];
				k++;
			}
		}
		for(int i=0;i<arr3.length;i++) {
			System.out.print(arr3[i]);
		}
		
		
		

	}

}
