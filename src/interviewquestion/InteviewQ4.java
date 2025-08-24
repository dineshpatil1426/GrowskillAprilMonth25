package interviewquestion;

import java.util.HashMap;
import java.util.Map;

/*
 Deloitte Interview Questions (QA API Automation )
 Write a program to store names using a Map and iterate through the entries.
*/
public class InteviewQ4 {

	public static void main(String[] args) {
		String str="Dinesh";
		printNameWithHashMap(str);
	}
	
	public static void printNameWithHashMap(String str) {
		
		HashMap<Integer,String> hashMap= new HashMap<Integer,String>();
		
		hashMap.put(101,"Dinesh");
		hashMap.put(102,"Raj");
		hashMap.put(103,"Aarav");
		hashMap.put(104,"Poonam");
		hashMap.put(105,"Mayuri");
		
		
		for(Map.Entry<Integer,String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey()+", "+entry.getValue());
		}
	}

}
