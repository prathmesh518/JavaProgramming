package Looping;

import java.util.Scanner;

public class CountChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println( "enter string");
		String s= sc.nextLine();
		char[] arr=new char[s.length()];

		for(int i=0;i<s.length();i++) {
			arr[i]=s.charAt(i);
		}
		
	
		
		for(int i=0;i<arr.length;i++) {
			int count =1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					arr[j]=' ';
					count++;
				}
			}
			if(arr[i]!=' ') {
				System.out.println(arr[i]+" = "+count);
			}
		}
//		
	}

}

