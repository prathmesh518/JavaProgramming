package StringProgramming;

public class Q1 {
// Q1 and Q2
	public static void main(String[] args) {
		
		String in="java is a programming language";
		String[] out=in.split(" ");
		int count=0;
		System.out.println(" by removing space");
		for(int i=0;i<out.length;i++){
			count++;
			System.out.print(out[i]);
		}
		
		System.out.println();
		System.out.println("count of words :"+count);
		
	}

}
