/*
7.Write a C program to find the sum of all even numbers between 1 to n.

*/
public class SumEven{
	public static void main(String x[]){
		System.out.println("printing sum of all even natural number upto 100");
		int i= 1;
		int n=100;
		int temp = 0;
		while (i<=n){
			if (i%2 == 0){
				temp +=i; 
				
			}	i++;		
		}System.out.println(temp);
	}
}