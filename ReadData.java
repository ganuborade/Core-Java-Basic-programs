import java.util.Scanner;

class ReadData
{
    public static void main(String arg[])
   {
      	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter x value : ");
	int x=sc.nextInt();
	System.out.println("Enter y value : ");
	int y=sc.nextInt();
	int sum=0;	
	for(int i=x;i<=y;i++)
	{
		
		sum=sum+i;		
	
	}  
      
       System.out.println("Sum numbers is :"+sum);

    }
}