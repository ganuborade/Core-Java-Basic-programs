import java.util.Scanner;
class Parrrun28
{
	public static void main(String []args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows: ");
		int r=sc.nextInt();
		int star=1;
		int space=r-1;
		
		for(int i=1;i<=r;i++)
		{
			for(int a=1;a<=star;a++)
			{
				System.out.print(" * ");
			}

			for(int b=1;b<=space;b++)
			{
				System.out.print("   ");
			}
			for(int c=1;c<=star;c++)
			{
				System.out.print(" * ");
			}
			if(i<=r/2)
			{
				
				star++;
				space-=2;
			}
			else
			{
				star--;
				space+=2;
			}


			System.out.println();
		}
	}
}