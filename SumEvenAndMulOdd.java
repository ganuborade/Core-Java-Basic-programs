import java.util.Scanner;
class SumEvenAndMulOdd 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int sumEven=0;
		int mulOdd=1;
		while(n!=0)
		{
			int digit=n%10;
			if(digit%2==0)
			{
				sumEven+=digit;
			}
			else
			{
				mulOdd*=digit;
			}
			n=n/10;
		}
		System.out.println(sumEven);
		System.out.println(mulOdd);
	}
}
