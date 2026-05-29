package Methods;
import java.util.*;


/**
 * Write a description of class Books here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Books
{
    String title;
    double price;
    public Books()
    {
        this("",0.0);
    }
    public Books(String t, double p)
    {
        title=t;
        price=p;
    }
    public void print()
    {
        System.out.println("Book title: "+title);
        System.out.println("Book price: "+ price);
    }
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        Author ob=new Author();
        System.out.println("Enter the author's name, email and gender");
        String n=sc.nextLine();
        String e=sc.next();
        String g=sc.next();
        Author ob2=new Author(n,e,g);
        ob2.print();
        Books ob3=new Books();
        System.out.println("Enter the book's title and price");
        String t=sc.nextLine();
        double p=sc.nextDouble();
        Books ob4=new Books(t,p);
        ob4.print();
    }
}