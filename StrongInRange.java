import java.util.Scanner;
class StrongInRange 
{
	public static void main(String[] args) 
	{
		for(int num=1;num<=50000;num++)
		{
			int temp=num;
			int sum=0;

			while(temp!=0)
			{
				int ld=temp%10;

				int fact=1;
				for(int i=1;i<=ld;i++)
				{
				fact=fact*i;
				}
				sum=sum+fact;

				temp=temp/10;
			}
				if(num==sum)
				{
					System.out.println(num);
				}

		}
		
		

	}
}
