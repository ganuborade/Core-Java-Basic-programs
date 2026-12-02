import java.util.Scanner;
class Pattrun22
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the rows: ");
		int row=sc.nextInt();
		int space=0;
		int star=(2*row-1);
		for(int i=1;i<=row;i++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("   ");
			}
			for(int b=1;b<=star;b++)		
			{
				System.out.print(" * ");
			}
			System.out.println();
			space++;
			star-=2;
		}
		
		
	}
}
