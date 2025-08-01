/*Q26. Write a java program to Check Number Is Neon Number or Not.
Example : A neon number is a number where the sum of digits of the square of the number is equal to the number.
*/
import java.util.*;
public class Neon{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number you want to check");
		int num = sc.nextInt();
		int a= 0;
		num*=num;
				
		while(num>0){
			a += num %10;
			num/=10;
			
			}
			System.out.println(a);
		}
	}
