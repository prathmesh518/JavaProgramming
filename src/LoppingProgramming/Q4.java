package LoppingProgramming;

public class Q4 {

	public static void main(String[] args) {
		// add each digit from number
		int num=48132;
		int add=0;
		while(num!=0) {
			int res=num%10;
			add+=res;
			num/=10;
		}
		System.out.println(add);

	}

}
