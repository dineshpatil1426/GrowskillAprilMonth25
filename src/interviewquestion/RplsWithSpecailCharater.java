package interviewquestion;

public class RplsWithSpecailCharater {

	public static void main(String[] args) {
		
		String s="tomorrow";
		String[] arr=s.split("");
		String s2="";
		int count=1;
		for(int i=0;i< arr.length;i++) {
			if(arr[i].equals("o")) {
				for(int j=0;j<count;j++) {
					s2=s2+"$";
				}
				count++;
			}else {
				s2=s2+arr[i];
			}
			
		}
		System.out.println(s2);

	}

}
