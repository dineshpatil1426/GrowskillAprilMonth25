package corejavapractice;

public class HighestOccurencesOfCharaters {

	public static void main(String[] args) {

		String str1 ="tommorow";
		String[] arr = str1.split("");
		
		int[] freq = new int[256];
		
		for (int i = 0; i < arr.length; i++) {
            char ch = arr[i].charAt(0); // Convert string to char
            freq[ch]++;
        }
		
		 char maxChar = ' ';
	     int maxCount = 0;
	     
	     for (int i = 0; i < 256; i++) {
	            if (freq[i] > maxCount) {
	                maxCount = freq[i];
	                maxChar = (char) i;
	            }
	        }
	     
	     System.out.println("Character with highest occurrence: '" + maxChar + "' occurred " + maxCount + " times.");
	}

}
