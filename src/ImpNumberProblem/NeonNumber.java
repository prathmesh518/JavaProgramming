package ImpNumberProblem;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =9;
		int num2=num*num;
		int add=0;
		while(num2!=0) {
			int res=num2%10;
			add+=res;
			num2/=10;
		}

		if(add==num) {
			System.out.println(num+" is neon number");
		}else {
			System.out.println(num+" is not neon number");
		}
	}

}
