/*Q42. Write a Java program to print all automorphic numbers between 1 and n. An automorphic number’s square
 ends with the number itself (e.g., 5² = 25).
 Explanation:
 Use loop to check square and a while loop to match last digits.*/
 import java.util.*;
 public class automorpic{
	 public static void main(String x[]){
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 // int Square = num * num;
		 int i = 1;
		 
		 while(i <= n){
			
			int Square = i * i;
			
			while(Square % 10 == i){
				System.out.println(i);
				break;
			}
			i++;
		 }
	 }
 }