//Q40. Write a java program to find all prime factors of a number.
import java.util.*;
public class pfactors{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		int i= 1;
		while (i <= num/2){
			//int num1 = num % 10;
			
			if (num % i == 0){
				 System.out.println(i);
				
				
			}
			i++;
			}
				
	}
	
}