package javaprogram;

import java.util.Iterator;

public class SlitFuncationMultiple {

	public static void main(String[] args) {
	
		//" "  Split by single space  "A B C" output: ABC
		String s1="A B C";
		String[] str1=s1.split(" ");
		for(int i=0;i<str1.length;i++) {
			System.out.print(str1[i]);
		}
		
		System.out.println();
		
		//"\\s+" Split by any whitespace  "A B\tC"  output: ABC
		String s2="A B\tC";
		String[] str2=s2.split("\\s+");
		
		for(int i=0;i<str2.length;i++) {
			System.out.print(str2[i]);
		}
		
		System.out.println();
		// ","  Split by comma "A,B,C"  output: ABC
		String s3="A,B,C";
		String[] str3=s3.split(",");
		
		for(int i=0;i<str3.length;i++) {
			System.out.print(str3[i]);
		}
		
		System.out.println();
		// ":"  Split by colon "A:B:C"  output: ABC
		String s4="A:B:C";
		String[] str4=s4.split(":");
		
		for(int i=0;i<str4.length;i++) {
			System.out.print(str4[i]);
		}
		
		System.out.println();
		// "-"  Split by dash "A-B-C"  output: ABC
		String s5="A:B:C";
		String[] str5=s5.split(":");
		
		for(int i=0;i<str5.length;i++) {
			System.out.print(str5[i]);
		}
		

	}

}
