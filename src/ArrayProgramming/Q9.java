package ArrayProgramming;

import java.util.Scanner;

public class Q9 {

	public static void main(String[] args) {
		// merge the two ArrAys? 
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of 1st array");
		int size1=s.nextInt();
		int arr1[]=new int[size1];
		System.out.println("enter element in 1st array of size :");
		for(int i=0;i<arr1.length;i++) {
			arr1[i]=s.nextInt();
		}
		System.out.println("enter the size of 2st array");
		int size2=s.nextInt();
		int arr2[]=new int[size2];
		System.out.println("enter element in 2st array of size :");
		for(int i=0;i<arr2.length;i++) {
			arr2[i]=s.nextInt();
		}
		int k=0;
		int arr3[]=new int[size1+size2];
		System.out.println(arr3.length);
		
		for(int i=0;i<arr3.length;i++) {
			if(i<arr1.length) {
				arr3[i]=arr1[i];
			}else {
				arr3[i]=arr2[k];
				k++;
			}
			 
		}
		for(int i=0;i<arr3.length;i++) {
			System.out.println(arr3[i]);
		}
	}

}
