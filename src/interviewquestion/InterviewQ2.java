package interviewquestion;

/*
Public Sapient QA Interview Question (3-5 yrs)
	Input: "Tomorrow"
	Expected Output:T$m$$rr$$$w
	Logic: Replace each ‘o’ with increasing number of $ signs dynamically.
*/

public class InterviewQ2 {

	public static void main(String[] args) {
		
		String str="Tomorrow";
		String str2="";
		int count=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='o') {
				count++;
				for(int j=0;j<count;j++) {
					str2=str2+'$';
				}
			}else {
				str2=str2+str.charAt(i);
			}
			
		}
		System.out.println(str2);

	}

}
