package JavaDS;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedLists {
	public void linkedListsFunction() {
		LinkedList<String> linkedNames = new LinkedList<>();
		linkedNames.add("zama");
		linkedNames.add("sne");
		linkedNames.add("spho");
		linkedNames.add(null);
		
//	    Iterator<String> it = linkedNames.iterator();
//	    while(it.hasNext()) {
//	    	System.out.println(it);
//	    	System.out.println(it.next());
//
//	    	
//	    }
	    for(String name : linkedNames ) {
	    	System.out.println(name);
	    }

	}

}
