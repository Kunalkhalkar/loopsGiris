//Q40. Write a java program to find all prime factors of a number.
import java.util.*;
public class pfactors{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int num = 24;//sc.nextInt();
		int i= 2;
		int j=2;
		while (i <= (num/2)){
			//int num1 = num % 10;
			
			if ((num/2) % i == 0){
				// System.out.println(i);
				
				while (j <=Math.sqrt(i)){
					System.out.println(j);
					j++;
				}
				
			}
			i++;
			
			}
				
	}
	
}