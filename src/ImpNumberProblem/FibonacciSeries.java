package ImpNumberProblem;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=10;
		int a=0;
		int b=1;
		for(int i=1;i<num-2;i++) {
			int sum=a+b;
			a=b;
			b=sum;
			System.out.println(sum);
		}
	
	}

}
