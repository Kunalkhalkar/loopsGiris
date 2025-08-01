/*
Q13. Write a java program to enter a number and print its reverse.*/

import java.util.*;
public class Rev{
	public static void main(String x[]){
		Scanner sc =  new Scanner(System.in);
		System.out.println("enter the number you want to reverse");
		int revi= sc.nextInt();
		int ans=0;
		
		while (revi > 0){
			int digit =revi %10;
			ans = ans * 10 + digit;
			revi /= 10;
			
		}
		System.out.println(ans);
		
	}
}