import java.util.Scanner;
class Paturn30
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows: ");
		int r=sc.nextInt();
		if(r%2==1)
		{
			int couple=1;
			int space=r-1;
			for(int i=1;i<=r;i++)
			{
				for(int a=1;a<=space;a++)
				{
					System.out.print("   ");
				}
				for(int b=1;b<=couple;b++)
				{
					System.out.print(" *    ");//couple means one star and one space combo 
				}
				if(i<=r/2)
				{
					space--;
					couple++;
				}
				else
				{
					space++;
					couple--;
				}
			   System.out.println("");
			}
		}
		else
		{
			System.out.println("Enter odd number of rows: ");
		}

	}
}

