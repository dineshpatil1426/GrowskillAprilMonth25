package interviewquestion;

public class VovelConsLogic1 {

	public static void main(String[] args) {
		
		String s= "GrowskillItu";
		String s1="aeiou";
		
		String s2=s.toLowerCase();
		
		String[] arr=s2.split("");
		
		int vovel=0;
		int consonent=0;
		
		for(int i=0;i<arr.length;i++) {
			if(s1.contains(arr[i])) {
				vovel++;
			}else {
				consonent++;
			}
			
		}
		System.out.println("Vovel count is : "+vovel);
		System.out.println("Consonet count is : "+consonent);
	}

}
