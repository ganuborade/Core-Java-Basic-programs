import java.util.Scanner;
class Parrrun27
{
	public static void main(String []args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows: ");
		int r=sc.nextInt();
		int star=r;
		int space=0;
		for(int i=1;i<=r;i++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("   ");
			}
				for(int b=1;b<=star;b++)
			{
				System.out.print(" * ");
			}
			if(i<=r/2)
			{
				star-=2;
				space++;
			}
			else
			{
				star+=2;
				space--;
			}
			System.out.println();
		}
	}
}