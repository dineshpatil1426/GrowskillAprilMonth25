package interviewquestion;

//Reverse words. Write a method that will take a string as an argument. The method will reverse the position of words and return it.
public class ReverseWord {

	
	public static void main(String[] args) {

		String sentence = "Dinesh    patil";

		//String[] words = sentence.trim().split("\\s+");
		
		String[] words = sentence.split(" ");

		String s3 = "";

		for (int i = words.length - 1; i >= 0; i--) {

			s3 = s3 + words[i];

			if (i != 0) {
				s3 = s3 + " ";
			}
		}
		System.out.println(s3);

	}

}
