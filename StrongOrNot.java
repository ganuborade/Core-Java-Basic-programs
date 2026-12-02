import java.util.Scanner;
class StrongOrNot 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		while(temp!=0)
		{
			int ld=temp%10;

			int fact=1;
			for(int i=1;i<=ld;i++)
			{
				fact=fact*i;
			}
			sum=sum+fact;

			temp=temp/10;
		}
		if(n==sum)
		{
			System.out.println(n+" is strong number");
		}
		else
		{
			System.out.println(n+" is not strong number");
		}

	}
}
