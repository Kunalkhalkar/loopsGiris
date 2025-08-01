/*
10.Write a C program to count the number of digits in a number.
*/
import java.util.*;
public class Count{
	public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	int a=sc.nextInt();
	int counter=0;
	
	while (a!=0){
		a= a / 10;
		counter ++;
	}
	System.out.println(counter);
}
}