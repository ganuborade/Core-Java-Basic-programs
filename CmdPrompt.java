import java.util.Scanner;

class CmdPrompt
{
	public static void main(String arg[])
	{
	
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter first integer value : ");
		int n1=sc.nextInt();
		System.out.println("Enter second decimal value value : ");
		double n2=sc.nextDouble();
		System.out.println("The sum of "+n1+" and "+n2+" is :"+(n1+n2));
		System.out.println("The multiplication of "+n1+" and "+n2+" is :"+(n1*n2));

				
        }
}