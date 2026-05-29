package Methods;
import java.util.*;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    String name;
    int age;
    double grade;
    public Student()
    {
        this("");
    }
    public Student(String N)
    {
        this(N,0,0.0);
    }
    public Student(String n, int a, double g)
    {
        name=n;
        age=a;
        grade=g;
    }
    public void printDetalis()
    {
        System.out.println("Name: "+name);
        if((age>=5)&&(age<=120))
        {
            System.out.println("Age: "+age);
        }
        else
        {
            System.out.println("Age: "+18);   
        }
        if((grade>=0.0)&&(grade<=4.0))
        {
            System.out.println("Grade: "+grade);
        }
        else
        {
            System.out.println("Grade: "+0.0);   
        }
    }
    public static void main()
    {
        Student ob=new Student();
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter name, age and grade");
        String na=sc.nextLine();
        int ag=sc.nextInt();
        double gr=sc.nextDouble();
        Student ob2=new Student(na);
        Student ob3=new Student(na,ag,gr);
        ob3.printDetalis();
    }
}