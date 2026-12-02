import java.util.Scanner;
class Pattrun10Program 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the rows and cols one by one: ");
		int row=sc.nextInt();
		int col=sc.nextInt();
		if(row==col)
		{
			for(int i=1;i<=row;i++)
			{
				for(int j=1;j<=col;j++)
				{
					if(i==1||i==row||i+j==(row+1))
					{
						System.out.print(" * ");
					}
					else
					{
						System.out.print("   ");
					}
					
				}
				System.out.println();
			}
		}
		else
		{
			System.out.println("Enter the rows and same: ");
		}
	}
}
