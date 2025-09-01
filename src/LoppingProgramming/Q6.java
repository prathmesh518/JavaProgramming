package LoppingProgramming;

public class Q6 {

	public static void main(String[] args) {
		// smallest and largest digit in number
		int num=28413;
		int max=num%10;
		int min=num%10;
		while(num!=0) {
			int res=num%10;
			if(max<res) {
				max=res;
			}
			if(min>res) {
				min=res;
			}
			num/=10;
		}
		System.out.println("small= "+max);
		System.out.println("large= "+min);
	}

}
