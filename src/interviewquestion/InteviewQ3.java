package interviewquestion;

/*
 Deloitte Interview Questions (QA API Automation )
 Write a code snippet to count the number of words and spaces in a string (e.g., input: "Welcome to India").
 
 */

public class InteviewQ3 {

	public static void main(String[] args) {

		String str="Welcome to India";
		int scount=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' ') {
			scount++;
			}
		}

		System.out.println(scount);
		String[] arr=str.trim().split("\\s+");
		int wordscount=arr.length;				
		System.out.println(wordscount);
	}

}
