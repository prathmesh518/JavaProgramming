package LoppingProgramming;

public class Q10 {

	public static void main(String[] args) {
//		armstrong number
		int num=153;
		int num1=num;
		int num2=num;
		int count=0;
		while(num1!=0) {
			count++;
			num1/=10;
		}
		
		int add=0;
		while(num2!=0) {
			int fact=1;
			
			int res=num2%10;
			for(int i=1;i<=count;i++) {
				fact=fact*res;
			}
			num2/=10;
			add+=fact;
		}
		if(add==num) {
			System.out.println("armstrong ");
		}else {
		System.out.println("not armstrong");
		}
		
	}

}
