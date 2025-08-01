/*Q39. Write a java program to find LCM of two numbers.*/
import java.util.*;
public class lcm{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int a = sc.nextInt();
		System.out.println("enter second number");
		int b = sc.nextInt();
		
		int lcm = (a>b) ? a : b;
		
		while(true){
			if(lcm % a == 0 && lcm % b == 0){
				System.out.println(lcm);
				break;
			}
		
		lcm++;
			
		}
	}
}