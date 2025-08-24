package array_collection;

public class SecondRepeatedChar {

	public static void main(String[] args) {

		String s = "aveva";
		String s1="";

		String[] arr = s.split("");

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					
					if(!s1.contains(arr[i])) {
						s1=s1+arr[i];
					}
				}
			}

		}
		System.out.println(s1.charAt(1));

	}

}
