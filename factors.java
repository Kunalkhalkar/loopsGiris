//Q17. Write a java program to find all factors of a number
import java.util.*;
public class factors{
	public static void main(String x[]){
		System.out.println("enter a number ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int i= 1;
		int num1 =num/2;
		
		while(i<=num1){
			if (num1 % i == 0){
				System.out.println(i);
			}
			i++;
		}
		
	}
}