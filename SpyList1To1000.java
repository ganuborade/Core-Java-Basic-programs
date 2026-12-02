import java.util.Scanner;
class SpyList1To1000
{
	public static void main(String[] args) 
	{
		
		for(int num=1;num<=10000;num++)
		{
			int temp=num;
			int sum=0;
			int mul=1;
			while(temp!=0)
			{
				int ld=temp%10;
				sum=sum+ld;
				mul=mul*ld;
				temp=temp/10;
				
			}
			if(sum==mul)
			{
				System.out.println(num);
			}
			
		
		}
		
	}
}

