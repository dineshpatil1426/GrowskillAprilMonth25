package interviewquestion;

public class RemoveSpaceString {

	public static void main(String[] args) {
		
		String s="java is object oriented Programing language";
		
		
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				System.out.print(s.charAt(i));
			}
			
		}
		
		//Logic 1
		/*
		String [] arr=s.split(" ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]);
		}
		*/
		//Logic 2
		/*
		String s2="";
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				s2=s2+s.charAt(i);
			}
			
		}
		System.out.println(s2);
		
		*/
		
		
		
		

	}

}
