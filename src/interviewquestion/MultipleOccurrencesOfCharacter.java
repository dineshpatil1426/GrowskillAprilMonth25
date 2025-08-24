package interviewquestion;

import java.util.HashMap;
import java.util.Map;

public class MultipleOccurrencesOfCharacter {

	public static void main(String[] args) {
		
		
		 String str = "tommorow";
		 
		 str.toLowerCase();
		 
		 HashMap<Character, Integer> charCountMap = new HashMap<>();
		 
		 for(char ch: str.toCharArray()) {
			 
				 charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
		 }
		 
		 char maxChar = ' ';
	     int maxCount = 0;
	     
	     for(Map.Entry<Character, Integer> entry:charCountMap.entrySet()) {
	    	 if(entry.getValue()>maxCount) {
	    		 maxChar=entry.getKey();
	    		 maxCount=entry.getValue();
	    	 }
	     }
	     
	     System.out.println("Character with highest occurrence: '" + maxChar + "' occurred " + maxCount + " times.");

		
		  

}

}
