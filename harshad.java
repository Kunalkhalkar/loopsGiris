/*Q41. Write a Java program to check whether a given number is a Harshad number 
(i.e., divisible by the sum of its digits) for numbers from 1 to n.A Harshad number (or Niven number) 
is an integer that is divisible by the sum of its digits when written in a given base. For example, in base 10, 
the number 18 is a Harshad number because the sum of its digits (1 + 8 = 9) divides 18 evenly. 
Harshad numbers can also be defined in other bases, where they are referred to as n-Harshad*/

import java.util.*;
public class harshad{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number to check harshad");
		int a= sc.nextInt();
		int temp = a;
		int digit =0;
		int add =0;
		boolean flag = false;
		while (a > 0){
			
			digit = a % 10;
			add = add + digit;
			
			//System.out.println(add);
			if (temp % add  ==0){
				flag = true;
				break;
			}a/=10;
		}
		if(flag){
			System.out.println("number is harshad");
		}else {
			System.out.println("number is not harshad");
		}
	}
}