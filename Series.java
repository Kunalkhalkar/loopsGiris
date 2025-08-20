/*Q51. Write a java program to display following series :
           	1  2  2  4  3  6  4  8  5  10  6  12   
*/
			
import java.util.*;
public class Series{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int num = 12; //sc.next.in();
		int i=1;
		
		while(i < num){
			if (i % 2 ==0){
				
			System.out.println(i);
		}i++;
		
		if(i %2 !=0) {
			System.out.println(i*2);
		}
			
		}
		
	}
}