package Methods;
import java.util.*;

/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    String name;
    long account_no;
    double balance;
    public BankAccount()
    {
        account_no=(long)((int)(Math.random()*Math.pow(10,7)));
    }

    public BankAccount(long a)
    {
        account_no= a;
    }

    public void deposit(double a)
    {
        balance+=a;
        System.out.println("Account number: "+a);
        System.out.println("New balance: "+balance);
    }

    public void withdraw(double a)
    {
        balance-=a;
        if(balance<0)
        {
            System.out.println("Account number: "+a);
            System.out.println("Insufficient Funds");
        }
        else
        {
            System.out.println("Account number: "+a);
            System.out.println("New balance: "+balance);
        }
    }

    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Press 1 to use system generated account number");
        System.out.println("Press 2 to use custom account number");
        System.out.println("Enter your choice");
        int ch=sc.nextInt();
        BankAccount ob1=new BankAccount();
        if(ch==2)
        {
            System.out.println("Enter the account number");
            long a=sc.nextLong();
            BankAccount ob2=new BankAccount(a);
        }
        else if(ch>2)
        {
            System.out.println("Invalid Input");
        }
        System.out.println("Press 1 to withdraw");
        System.out.println("Press 2 to deposit");
        System.out.println("Press 3 to transfer");
        System.out.println("Enter your choice");
        int c=sc.nextInt();
        switch(c)
        {
            case 1:
                System.out.println("Enter withdraw amount");
                double w=sc.nextDouble();
                ob1.withdraw(w);
                break;
            case 2:
                System.out.println("Ente amount to be deposited");
                double d=sc.nextDouble();
                ob1.deposit(d);
                break;
            case 3:
                System.out.println("Enter amount to be transfered");
                double t=sc.nextDouble();
                System.out.println("Enter account to be transfered");
                long acc=sc.nextLong();
                ob1.withdraw(t);
                BankAccount ob3=new BankAccount(acc);
                ob3.deposit(t);
                break;
            default:
                System.out.println("Invalid Input");
        }
    }
}