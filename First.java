//Q18. Write a java program to find the first and last digit of a number.
import java.util.*;
public class First{
	public static void main(String x[]){
		System.out.println("enter a number to swap number");
		Scanner sc = new Scanner(System.in);
		int num =sc.nextInt();
		int temp = num;
		int count = 0;
		
		while(temp >0){
			
			count++;
			temp /=10;
		}
		//System.out.println(count);
		temp = num;
		int p =(int)Math.pow(10, --count);
		count++;
		int first = temp / p;
		int last = (num % 10);
		last *=p;
		temp = temp%p;
		temp = temp /10;
		temp = temp *10;
		
		temp = last + temp + first;
		System.out.println(temp);
		
		
	}
}