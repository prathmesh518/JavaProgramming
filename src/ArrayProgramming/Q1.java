package ArrayProgramming;

public class Q1 {

	public static void main(String[] args) {
		// 1.Find the AverAge oF the 5 elements
		int[] arr= {10,20,30,40,50};
		int add=0;
		int count=0;
		for(int i=0;i<arr.length;i++) {
			add+=arr[i];
			count++;
		}
     
		System.out.println("average of 5 element array is ="+ add/count);
	}

}
