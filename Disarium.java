/*
Q45. Write a Java program to check whether a given number is a Disarium number or not,
 and display all Disarium numbers up to n.
 A Disarium number is a number whose sum of its digits powered with their respective
 positions is equal to the number itself.
 Example: 135 is a Disarium number because 1¹ + 3² + 5³ = 1 + 9 + 125 = 135.
Explanation:
 Use a loop to count digits. Use another loop to extract each digit and calculate the digit 
 raised to its position power using only loops (no Math.pow()). Check if the sum 
 equals the original number.
 */
 import java.util.*;
 public class Disarium{
	 public static void main(String x[]){
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter a number");
		 int num = sc.nextInt();
		 int count = 0;
		 int temp = num;
		 int ans=0;
		 
		 while(num >0 ){
			 num /=10;
			 count++;
		 }
		 num = temp;
		 while(num > 0){
			 int digit = num %10;
			 ans +=  digit * (count * digit)//(int)Math.pow(digit , count);
			 count--;
		 
		 num/=10;
		 }
		  String str = temp == ans ? "number is a Disarium":"number is not Disarium";
		System.out.println(str);
		 
	 }
 }