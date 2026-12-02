import java.lang.*;
import java.util.*;
class MyFirstCode 
{
	public static void main(String [] args )
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("==============================================");
		System.out.println("       WELCOME TO ");
		System.out.println("    SIMPLE CALCULATOR");
		System.out.println("==============================================");
		System.out.println("Enter 1 to Addition ");
		System.out.println("Enter 2 to Subtraction ");
		System.out.println("Enter 3 to Multiplication ");
		System.out.println("Enter 4 to Divition ");
		System.out.println("=============================================");
		int choice;
		System.out.print("Enter your choice : ");
		choice=sc.nextInt();
		System.out.println("=============================================");
		System.out.println("You choose option "+choice);
		System.out.print("Enter the two numbers one by one :");
		double num1,num2;
		num1=sc.nextDouble();
		num2=sc.nextDouble();
		if(choice==1)
		{
			
			System.out.println("The sum of given two numbers is : " +(num1+num2));
		
		}
		else if(choice==2)
		{
			System.out.println("The Diffrence of given two numbers is :" +(num1-num2));
		}
		else if(choice==3)
		{
			System.out.println("The product of given two numbers is :" +(num1*num2));
		}
		else if(choice==4)
		{
			System.out.println("The division of given two numbers is :" +(num1/num2));
		}
		System.out.println("=============================================");
		System.out.println("Thank you..!! ");
		System.out.println("=============================================");

	}

}
