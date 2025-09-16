public class StringExample {
	public static void main(String args[]) {
		String string = "malayalam";
		int flag = 1;
		for(int i = 0; i < string.length()/2; i++) {
			if(string.charAt(i)==string.charAt(string.length()-1-i)) {
				flag = 0;
				break;
			}
		}
		if(flag==0) {
			System.out.print("Not a Palindrome");
		}
		else {
			System.out.println("Palindrome");
		}
	}
}