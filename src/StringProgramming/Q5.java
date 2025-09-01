package StringProgramming;

public class Q5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="qwertyuiopasdfghjklpxcvbnm";
		
		char[] s1=s.toCharArray();
		int count=0;
		for(int i=0;i<s1.length;i++) {
			for(int j=i+1;j<s1.length;j++) {
				if(s1[i]==s1[j]) {
					s1[j]=' ';
				}
			}
			if(s1[i]!=' ') {
				count++;
			}
		}
		if(count==26) {
			System.out.println("panagram");
		}else {
			System.out.println("not panagram");
		}
		
	
	}
}


