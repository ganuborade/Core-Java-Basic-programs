import java.util.Scanner;
class Pattrun19Program 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the rows and cols one by one:	");
		int row=sc.nextInt();
		int col=sc.nextInt();
		char var='A';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				
					System.out.print(var+" ");
					var++;
			}
			System.out.println();
		}
		
		
	}
}
