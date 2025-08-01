/*Q35. Write a java program to find the frequency of each digit in a given integer.
*/
import java.util.*;
public class frequency{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int num = sc.nextInt();
		System.out.println("enter the key u want to find frequency");
		int key =sc.nextInt();
		int count = 0;
		while(num>0){
			int digit = num%10;
			num /=10;
			
			if(digit == key){
				count++;
			}
			
		}
		System.out.println("numer "+key + " is present "+count+ " times");
	}
}