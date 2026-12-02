import java.util.*;
class CalculateSum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		double num1,num2,sum;
		System.out.println("Enter the two numbers one by one : ");
		num1 = sc.nextDouble();
		num2 = sc.nextDouble();
		sum=num1+num2;
		System.out.println("The sum of " + num1 + " + " + num2 +" is = " + sum);
		sc.close();
	}
}
