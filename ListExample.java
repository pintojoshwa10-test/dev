import java.util.ArrayList;
import java.util.List;

public class ListExample {
	public static void main(String args[]) {
		List<Integer> arraylist = new ArrayList<>();
		arraylist.add(13);
		arraylist.add(18);
		arraylist.add(20);
		arraylist.add(1);
		arraylist.add(12);
		arraylist.add(6);
		arraylist.add(14);
		for(int i : arraylist) {
			System.out.print(i+" ");
		}
	}
}