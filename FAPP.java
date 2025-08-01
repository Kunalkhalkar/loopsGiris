// write a program to check a number that is present in fibonacci series or not?

import java.util.*;
public class FAPP{
	public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the number");
	int limit = sc.nextInt();
	System.out.println("enter the number you want to find");
	int digit = sc.nextInt();
	
	int f1 =0;
	int f2 =1;
	int fib=0;
	boolean flag= false;
	System.out.printf("%d \t%d \t",f1, f2);
	while (limit >=0){
		
		fib= f1+f2;
		f1= f2;
		f2 = fib;
		
		System.out.printf("%d \t",fib);
		limit--;
		if (fib == digit){
			flag = true;
		}
		
	}
	if (flag){
			System.out.println("number is present");
		}
		else {
			System.out.println("number is not present");
		}
	}
}

