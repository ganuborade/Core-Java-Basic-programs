import java.util.Scanner;
class  TempVairiable
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter two integer: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int temp=0;
		for(int i=1;true;i++)
		{
			temp=a;
			a=b;
			b=temp;
			System.out.println(a);
			
			System.out.println(b);

			break;
			
		}


	}
}
