package ImpNumberProblem;

public class Palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=11211;
		int num=num1;
		int rev=0;
		while(num!=0){
			int res=num%10;
			rev=rev*10+res;
			num/=10;
		}
		if(rev==num1) {
			System.out.println("palindrom");
		}else {
			System.out.println("not palindrom");
			}
		}

	}


