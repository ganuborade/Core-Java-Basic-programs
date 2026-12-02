import java.util.Scanner;
class BankMoney
{

    public static void main()
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("====================================");
       System.out.println("Enter Account Holder Name: ");
       String name=sc.next();
       System.out.println("Enter Account Number: ");
       int acNo=sc.nextInt();
       System.out.println("Enter Initial Balance: ");
       int Inbalance=sc.nextInt();
       System.out.println("====================================");
        System.out.println("Enter your choice: ");
        int choice=sc.nextInt();
       System.out.println("====================================");
        System.out.println("1.Withdraw an Amount: ");
        System.out.println("2.Deposite an Amount: ");
       System.out.println("3.Check Balance: ");
        System.out.println("4.Display account Details: ");
        System.out.println("5.Exit: ");
    

       while(choice!=5)
       {
            if(choice==1)
            {
                withdraw();
            }
            else if(choice==2)
            {
                deposit();
            }
            else if(choice==3)
            {
                checkbalance();
            }
            else if(choice==4)
            {
                displayacc();
            }
            else
			{
                System.out.println("Invalid Input: ");
            }
        }
    }

    public static void withdraw()
    {


        
    }
    public static void deposit( )
    {

    }
    public static void checkbalance()
    {

    }
    public static void displayacc()
    {

    }
}