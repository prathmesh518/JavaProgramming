package LoppingProgramming;

public class Q7 {

	public static void main(String[] args) {
		//  reverse the number
		int num=54321;
		int rev=0;
		while(num!=0) {
			int res=num%10;
			rev=rev*10+res;
			num/=10;
		}
		System.out.println(rev);
	}

}
