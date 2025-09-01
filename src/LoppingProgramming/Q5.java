package LoppingProgramming;

public class Q5 {

	public static void main(String[] args) {
		// average value of digit in given number
		int num=12345;
		int count=0;
		int add=0;
		while(num!=0) {
			int res=num%10;
			count++;
			add+=res;
			num/=10;
		}
		System.out.println(add/count);
		System.out.println(count);
		System.out.println(add);
	}

}
