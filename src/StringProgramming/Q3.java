package StringProgramming;

public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String in="testyantra";
		String[] res = in.split("");
		for(int i=0;i<res.length;i++) {
			switch(res[i]) {
			case "a":
				res[i]=null;
				break;
			case "e": 
				res[i]=null;
				break;
			case "i":
				res[i]=null;
				break;
			case "o":
				res[i]=null;
				break;
			case "u":
				res[i]=null;
				break;
	
		    }
		}
		for(int i=0;i<res.length;i++) {
			if(res[i]!=null) {
				System.out.print(res[i]);
			}
		}
	}

}
