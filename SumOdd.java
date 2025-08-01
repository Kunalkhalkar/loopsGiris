/*
8.Write a C program to find the sum of all odd numbers between 1 to n.
*/
public class SumOdd{
	public static void main(String x[]){
		int i= 1;
		int n= 100;
		int temp = 0;
		
		while (i<=n){
			if (i % 2 !=0){
				temp += i;
			}i++;
		}System.out.println(temp);
	}
}