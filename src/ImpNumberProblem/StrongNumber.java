package ImpNumberProblem;

public class StrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=145;
		int num =num1;
		int add=0;
		while(num!=0){
			int res=num%10;
			int fact=1;
			for(int i=0;i<=res;i++) {
				fact*=i;
			}
			add+=fact;
			num/=10;
		}
		if(add==num) {
			System.out.println(num1+" is strong number");
		}else {
			System.out.println(num1+" is not strong number");
		}
	}

}
