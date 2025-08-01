/*
9.Write a C program to print a multiplication table of any number.*/

import java.util.*;
public class Table{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int i=sc.nextInt();
		int j=1;
		int temp =0;
		
		while(j<=10){
			temp = i*j;
			System.out.println(i+" * "+ j+" = "+ temp);
			j++;
			
		}
	}
}