/*6.Write a C program to find the sum of all natural numbers between 1 to n.
*/
public class SumNat{
	public static void main(String x[]){
		int n= 100;
		int i=1;
		int temp=0;
		
		while(i<=n){
			temp +=i;
			i++;
			
			
		}System.out.println(temp);
	}
}