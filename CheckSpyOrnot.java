import java.util.Scanner;
class CheckSpyOrnot 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number : ");
		int n=sc.nextInt();
		int sum=0;
		int mul=1;
		while(n!=0)
		{
			int ld=n%10;
			sum=sum+ld;
			mul=mul*ld;
			n=n/10;
		}
		if(sum==mul)
		{
			System.out.println("Spy number");
		}
		else {
			System.out.println(" Not spy number");
		}
	}
}

