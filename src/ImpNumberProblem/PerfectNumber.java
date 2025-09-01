package ImpNumberProblem;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=6;
		int ad=0;
		for(int i=1;i<num;i++) {
			if(num%i==0) {
				ad+=i;
			}
		}
		if(ad==num) {
			System.out.println(num+" is perfect number");
		}else {
			System.out.println(num+" is not perfect number");
		}

	}

}
