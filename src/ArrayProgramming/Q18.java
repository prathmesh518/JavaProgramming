package ArrayProgramming;

public class Q18 {

	public static void main(String[] args) {
		//sum odd number
		int[] arr= {1,2,3,4,5,6,7,8,9};
		int add=0;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				add+=arr[i];
			}
		}
		System.out.println(add);

	}

}
