/*
Q16. Write a java program to find power of a number.*/
import java.util.*;
public class power{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the base number ");
		int base = sc.nextInt();
		System.out.println("enter the exponent number ");
		int exponent = sc.nextInt();
		int i = 1;
		while (i < exponent){
			base *=base;
			i++;
		}
		System.out.println(base);
	}
}