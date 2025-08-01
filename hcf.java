/*Q38. Write a java program to find HCF (GCD) of two numbers.
*/
import java.util.*;
public class hcf{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int a = sc.nextInt();
		System.out.println("enter second number");
		int b = sc.nextInt();
		
		while (a != b){
			if(a > b){
				a -=b;
			}else{
				b-=a;
			}
		}
		System.out.println("highest common factor is "+ a);
	}
}