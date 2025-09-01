package LoppingProgramming;

public class Q3 {

	public static void main(String[] args) {
		// count no.of digit
		int num=48132;
		int count=0;
		while(num!=0) {
			count++;
			num/=10;
		}
		System.out.println(count);
	}

}
