import java.util.Scanner;
class SumEvenOddDigits 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num=sc.nextInt();
		int evenSum=0;
		int oddSum=0;
		while(num!=0&&num>0)
		{
			int ld=num%10;
			if(ld%2==0)
			{
				evenSum+=ld;
			}
			else
			{
				oddSum+=ld;
			}
			num/=10;
		}
		System.out.println("The sum of even digits is: "+evenSum);
		System.out.println("The sum of 0dd digits is: "+oddSum);
	}
}
