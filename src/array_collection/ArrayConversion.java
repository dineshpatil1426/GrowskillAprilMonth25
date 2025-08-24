package array_collection;

public class ArrayConversion {

	public static void main(String[] args) {


		String[] arr= {"t","r","v"};
		/*
		   String join= String.join("", arr);
		   System.out.println(join);
		   */
		System.out.println(joinString(";", arr));  
	}
	
	public static String joinString(String saparater,String...value) {
		
		StringBuilder sb= new StringBuilder();
		int end=0;
		for(String s: value) {
			if(s!=null) {
				sb.append(s);
				end=sb.length();
				sb.append(saparater);
			}
		}
		return sb.substring(0, end);
		
	}

}
