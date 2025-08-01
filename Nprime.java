//Q30. Write a java program to display 1 to nth Prime Number.
import java.util.*;
public class Nprime{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number upto that u want to print prime numbers");
		int n = sc.nextInt();
		int i = 2;
		int j = 1;
		int k = n;
		
		boolean flag = false;
		while(j < k){
			
		while(i <= n){
			if(n % i ==0){
				flag = true;
				break;
			}
			i++;	
		}
		if (flag){
			
			System.out.println(i);
		}
		j++;
		}
	}
}