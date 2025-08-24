package array_collection;

public class VovelContaArray {

	public static void main(String[] args) {
		
		String str = "GrowSkillit";
		String str1="aeiou";
		
		String [] arr=str.split("");
		
		int Vovel=0;
		int consonet=0;
		
		for(int i=0;i<arr.length;i++) {
			if(str1.contains(arr[i])) {
				Vovel++;
			}else {
				consonet++;
			}
		}
		
		System.out.println(Vovel);
		System.out.println(consonet);
		
		}

}
