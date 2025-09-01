package ArrayProgramming;

import java.util.Scanner;

public class Q12 {

	public static void main(String[] args) {
		// 12.Print A ChArACter in lAst And First ChArACter ?

		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array :");
		int size=s.nextInt();
		char arr[]=new char[size];
		System.out.println("enter the char element of array :");
		for(int i=0;i<arr.length;i++) {
			arr[i]=s.next().charAt(0);
		}
		System.out.println(arr[0]);

		System.out.println(arr[arr.length-1]);
	}

}
