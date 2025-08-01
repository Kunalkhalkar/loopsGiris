/*
Q11. Write a java program to calculate the sum of digits of a number.
*/
import java.util.*;
public class CalcSum{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		int a= sc.nextInt();
		int temp = 0;
		
		while(a !=0){
			
			int j = a%10;
			a = a/10;
			temp += j;
			
		}System.out.println(temp);
		
	}
}