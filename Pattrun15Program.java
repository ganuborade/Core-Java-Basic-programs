import java.util.Scanner;
class Pattrun15Program 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the rows and cols one by one:	");
		int row=sc.nextInt();
		int col=sc.nextInt();
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=col;j++)
			{
				
					System.out.print(" "+i+" ");
			}
			System.out.println();
		}
		
		
	}
}
