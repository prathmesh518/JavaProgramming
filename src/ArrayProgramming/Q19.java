package ArrayProgramming;

public class Q19 {

	public static void main(String[] args) {
		// pallindrome or not
		char[] arr= {'M','A','L','A','Y','A','L','A','M'};
		char[] arr2= {'M','A','L','A','Y','A','L','A','M'};
		int start=0;
		int end=arr.length-1;
		while(start<end) {
			char temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==arr2[i]) {
			    count++;
			}
		}
		if(count==arr2.length) {
			System.out.println("pal");
		}else {
			System.out.println("not pal");
		}
		
	}

}
