import java.util.Scanner;
class MulOfEvenOddDigits 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int evenMul=1;
		int oddMul=1;
		while(n!=0)
		{
			int ld=n%10;
			if(ld%2==0)
			{
				evenMul*=ld;
			}
			else
			{
				oddMul*=ld;
			}
			n/=10;
		}
		System.out.println("The mul of even digits is : "+evenMul);
		System.out.println("The mul of odd digits is : "+oddMul);
	}
}
