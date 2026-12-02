import java.util.Scanner;
class AnthropicNumber 
{
	public static void main(String[] args) 
	{
		
		
			Scanner sc = new Scanner(System.in);
			System.out.print("Eneter a number: ");
			int num = sc.nextInt();//25
			int square = num*num;//625
			boolean flag = true;
			while (num!=0)
			{
				if((num%10)==(square%10))
				{
					num = num/10;
					square = square/10;
				}
				else
				{
					flag = false;
					break;
				}
			}
			if (flag)
			{
				System.out.println("Automorphic Number");
			}
			else
			{
				System.out.println("Not Automorphic  Number");
			}
	}
}
