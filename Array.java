public class Array {
	public static void main(String args[]) {
		int a[] = {3,5,2,7,0};
		for(int i : a) {
			if(i%2==0) {
				System.out.println("Even");
				continue;
			}
			System.out.println("Odd");
		}
	}
}