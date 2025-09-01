package ArrayProgramming;

import java.util.Scanner;

public class Q11 {

	public static void main(String[] args) {
		// 12.Print mUltiPle oF 5 in given ArrAy?
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array :");
		int size=s.nextInt();
		int arr[]=new int[size];
		System.out.println("enter the element of array :");
		for(int i=0;i<arr.length;i++) {
			arr[i]=s.nextInt();
		}

		for(int i=0;i<arr.length;i++) {
			if(arr[i]%5==0) {
			System.out.println(arr[i]);
			}
		}
	}

}
