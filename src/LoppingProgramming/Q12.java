package LoppingProgramming;

public class Q12 {

	public static void main(String[] args) {
		// factor
		int num=8;
		int s=1;
		while(s<=num) {
			if(num%s==0) {
				System.out.println(s);
			}
			s++;
		}
	}

}
