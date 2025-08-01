/*Q44. Write a Java program to check whether a given number is a Kaprekar number or not, 
and to display all Kaprekar numbers up to n.
A Kaprekar number is a non-negative integer, the representation of whose square can be split into two parts 
that add up to the original number itself.
 For example:
9² = 81 → split as 8 and 1 → 8 + 1 = 9
45² = 2025 → split as 20 and 25 → 20 + 25 = 45
*/
import java.util.*;
public class karprekar{
	public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	int num = 45; //sc.nextInt();
	int square = num * num;
	int count = 0;
	int digitsum =0;
	int temp = square;
	int digit =0;
	
	while(square >0){
		square /= 10;
		count++;
		 if(count > 2){
			 count--;
		 }
	}
	square = temp;
	int p = (int)Math.pow(10, count);
	//System.out.println(count);
	while (square > 0){
		
		digit += square % p; //digit add krun store krto
		square /= p ;
		System.out.println(digit);
		
		
	}
	
	if (digit == num){
		System.out.println("number is kaprekar");
	}
	else {
		System.out.println("not karprekar");
	}
	
}
}