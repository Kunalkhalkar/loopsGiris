/*Q28. Write a java program to Check Number Is Spy Number or Not.
Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
 	Input : 1412
	Output : Spy Number
	Explanation :
	sum = (1 + 4 + 1 + 2) = 8
	product = (1 * 4 * 1 * 2) = 8
	since, sum == product == 8
*/
import java.util.*;
public class Spy{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int temp = num;
		int mult =1;
		int sum = 0;
		while(num>0){
			sum += num%10;
			num /=10;
		}
		//System.out.println(sum);
		num= temp;
		while(num >0){
			mult *= num%10;
			num/=10;
			
		}
		//System.out.println(mult);
		String decide = sum == mult ? "Spy number" : "Not a Spy";
		System.out.println(decide);
	}
}