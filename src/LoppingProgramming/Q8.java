package LoppingProgramming;

public class Q8 {

	public static void main(String[] args) {
		// check number is palindrom or not
		int num=112211;
		int num1=num;
		int rev=0;
		while(num1!=0) {
			int res=num1%10;
			rev=rev*10+res;
			num1/=10;
		}
		if(num==rev) {
			System.out.println("palindrom");
		}else {
		System.out.println("not palindrom");
		}
	}

}
