package ImpNumberProblem;

public class SunnyNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=18;
		int num1=num+1;
		int pro=0;
		for(int i=1;i<=num1;i++) {
			if(i*i==num1) {
				pro=i*i;
				break;
		}
		}
		if(pro==num1) {
			System.out.println(num+" is Sunny number");
		}else {
			System.out.println(num+" is not sunny number");
		}

	}

}
