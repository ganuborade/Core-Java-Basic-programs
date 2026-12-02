import java.util.Scanner;
class  EvenOdd
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int countEven=0;
		int countOdd=0;
		while(n!=0)
		{
			if(n%2==0)
			{
				countEven++;
			}
			else
			{
				countOdd++;
			}
			n=n/10;
		}
		System.out.println(countEven);
		System.out.println(countOdd);
	}
}
