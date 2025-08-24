package array_collection;

import java.util.ArrayList;
import java.util.List;

public class AlClass1 {

	public static void main(String[] args) {
		

		List l = new ArrayList();
		
		l.add("Dinesh");
		l.add("Patil");
		l.add(104);
		l.add(15000000L);
		l.add("Aarav patil");
		l.add(150.50);
		l.add(45.55F);
		l.add(true);
		l.add('c');
		
		System.out.println(l);
		
		l.remove(2);
		System.out.println(l);
		
		
	}

}
