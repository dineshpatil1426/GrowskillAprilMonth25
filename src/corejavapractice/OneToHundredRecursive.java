package corejavapractice;

//Print 1 to 100 Without Using for/while/do-while Loop in Code || Using Recursive
import java.util.stream.IntStream;

public class OneToHundredRecursive {

	public static void main(String[] args) {
		//printNum(1);
		
		IntStream.range(1, 101).forEach(e->System.out.println(e));

	}
	
	public static void printNum(int num) {
		if(num<=100) {
			System.out.println(num);
			num++;
			printNum(num);
		}
	}

}
