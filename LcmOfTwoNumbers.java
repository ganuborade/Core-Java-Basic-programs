import java.util.Scanner;
class LcmOfTwoNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter two numbers : ");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		for(int i=1;true;i++)
		{
			if(n1*i%n2==0)
			{
				System.out.println("Cnf is : "+(n1*i));
				break;
			}
		}
	}
}
