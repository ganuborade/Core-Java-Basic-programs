import java.util.Scanner;
class  EvenOddSum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int countEvenSum=0;
		int countOddSum=0;
		while(n!=0)
		{
			int digit=n%10;
			if(digit%2==0)
				{
				countEvenSum+=digit;
			 }
			else
				{
				countOddSum+=digit;
			}
			n=n/10;
			
		}
		System.out.println(countEvenSum);
		System.out.println(countOddSum);
	}
}
