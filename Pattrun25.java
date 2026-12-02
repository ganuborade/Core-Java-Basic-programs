import java.util.Scanner;
class Pattrun25
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the rows: ");
		int r=sc.nextInt();
		int star=1;
		int space=r/2;
		if(r%2==1)
		{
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
					star++;
					space--;
				}
				else
				{
					star--;
					space++;
				}
				
			
				System.out.println();
			}
		}
		else
		{
			System.out.println("enter the odd number rows");
		}
	}
}
