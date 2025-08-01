/*Q12. Write a java program to calculate the product of digits of a number.*/
import java.util.*;
public class CalcProduct{
	public static void main(String x[]){
	Scanner sc = new Scanner (System.in);
	int a = sc.nextInt();
	int temp = 1;
	int j =1;
	while (a !=0){
		 j = a % 10;
		 a = a / 10;
		temp = j * temp;
		
		
	}System.out.println(temp);
}
}