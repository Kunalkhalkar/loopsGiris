/*Write a Java program to find the largest and smallest digit of a given number.
 Explanation:
 Use a while loop to extract digits, compare each digit to track max and min.*/
 import java.util.*;
 public class MinMax{
	 public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number to find small and large digit");
		int a = sc.nextInt();//43281;
		int max = 0;
		int min = 9;
		while(a > 0 ){
			int digit = a % 10;
			
			if (digit > max){// jr digit max peksha motha asla tr max madhe digit chi value taku
				max = digit;
			}
			if (digit < min){ // jr digit lahan asla tr min madhe digit chi value taku
				
				min = digit;
			}
			a/=10;
		}System.out.println(max);
		System.out.println(min);
	 }
 }