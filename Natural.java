/*
1.Write a java program to print all natural numbers from 1 to n. - using while loop

*/
import java.util.*;
public class Natural{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the natural number upto you want to print");
		int n= sc.nextInt();
		int i=1;
		while (i<=n){
			System.out.println(i);
			i++;
		}
	}
}