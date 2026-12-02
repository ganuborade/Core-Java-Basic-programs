import java.util.Scanner;
class PalindromOrNot 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int temp=n;
		int reverce=0;
		while(n!=0)
		{
			int digit=n%10;
			reverce=reverce*10+digit;
			n=n/10;
		}
		if(reverce==temp)
		{
		    System.out.println("  Palindrom");
		}
		else
		{
		    System.out.println("  Not Palindrom");
		}
		
		
		
	}
}
