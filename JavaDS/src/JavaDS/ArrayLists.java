package JavaDS;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayLists {
	ArrayList<String> arrayListNames = new ArrayList<>();
//	ArrayList<Integer> ages = new ArrayList<>(Arrays.asList(10,12,60));
	
	public boolean addToList(int position, String element) {
		try {
			arrayListNames.add(element);
	
		}catch(IndexOutOfBoundsException ex) {
			return false;
		}
		return true;
		
	}
		

	public void emptyList() {
		arrayListNames.clear();
		
	}
	

}
