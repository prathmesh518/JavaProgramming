package ImpNumberProblem;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num =12;
		int num1=30;
	
		for(int j=num;j<=num1;j++) {
			int count=0;
			for(int i=1;i<=j;i++) {
				if(j%i==0) {
					count++;
				}
			}
		if(count==2) {
			System.out.println(j+" is prime number");
		}
		}
	}

}
