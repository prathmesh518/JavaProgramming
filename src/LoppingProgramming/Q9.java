package LoppingProgramming;

public class Q9 {

	public static void main(String[] args) {
		//xylem or phloem
		int num2=1234;
		int num =num2/10;
		int num1=num2%10;
		int addm=0;
		while(num>9) {
			int res=num%10;
			addm+=res;
			num/=10;
		}
		int addo=num+num1;
		if(addm==addo) {
				System.out.println("Xylem");
			}else {
			System.out.println("phloem");
			}
			System.out.println(addm);
		    System.out.println(addo);
		}
		
	}


