/*Q41. Write a Java program to check whether a given number is a Harshad number (i.e., divisible by the sum of its digits) for numbers from 1 to n.
Explanation: Use a loop to iterate through numbers, then another loop to find sum of digits, then check divisibility.
*/
import java.util.*;
public class harshadN{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int j = 100;
		boolean flag = false;
		int add = 0;
		int digit =0;
		int i = 1;
		while(i < j){
			
		while(i > 0){
			digit = i % 10;
			add = add + digit;
			
			if (add % i ==0){
				flag = true;
				break;
			}else {
				break;
			}
			
		}
		if (flag){
			System.out.println(i);
		}
		i++;
	}
	
	}
}