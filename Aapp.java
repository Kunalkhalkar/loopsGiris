/*
WAP to input number from keyboard and check number is armstrong or not?
*/
import java.util.*;
public class Aapp{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the number to check armstrong");
		int num =sc.nextInt();
		int count =0;
		int temp =num;
		
		while(temp > 0){
			temp = temp / 10;
			count++;
		}
		//System.out.println(count);
		temp = num;
		while (temp > 0){
			int rem = temp % 10;
			temp 
		}
		
	}
}
