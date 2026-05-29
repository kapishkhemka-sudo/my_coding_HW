package Methods;
import java.util.*;


/**
 * Write a description of class PayRoll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employee
{
    String name;
    double hourlyRate;
    int hoursWorked;
    public Employee()
    {
        this("");
    }
    public Employee(String N)
    {
        this(N,0.0,0);
    }
    public Employee(String n, double r, int h)
    {
        name=n;
        hourlyRate=r;
        hoursWorked=h;
    }
    public double pay()
    {
        double p=hoursWorked*hourlyRate;
        if(hoursWorked>40)
        {
            p*=1.5;
        }
        return p;
    }
    public void print()
    {
        System.out.println("Employee name: "+name);
        System.out.println("Employee hourly rate"+ hourlyRate);
        System.out.println("Hours worked: "+hoursWorked);
        System.out.println("Total pay: "+pay());
    }
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        Employee ob=new Employee();
        System.out.println("Enter the name, hourly rate and hours worked by employee");
        String n=sc.nextLine();
        double r=sc.nextDouble();
        int h=sc.nextInt();
        Employee ob2=new Employee(n);
        Employee ob3=new Employee(n,r,h);
        ob3.print();
    }
}