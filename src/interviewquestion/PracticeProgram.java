package interviewquestion;

import java.util.HashMap;
import java.util.Map;

public class PracticeProgram {

	public static void main(String[] args) {

		HashMap<Integer, String> map= new HashMap<Integer, String>();
		
		map.put(101, "Dinesh");
		map.put(102, "Poonam");
		map.put(103, "Aarav");
		map.put(104, "Mayuri");
		map.put(105, "Gaurav");
		map.put(106, "Guaravi");
		
		for(Map.Entry<Integer,String> entry:map.entrySet()) {
			System.out.println(entry.getKey()+" "+entry.getValue());
		}

	}

}
