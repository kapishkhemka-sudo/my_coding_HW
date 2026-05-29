package Methods;
import java.util.*;

/**
 * Write a description of class Rectangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Rectangle
{
    Scanner sc=new Scanner (System.in);
    double length, breath;
    public Rectangle()
    {
        this(0.0);
    }

    public Rectangle(double l)
    {
        this(l,0.0);
    }

    public Rectangle(double L, double B)
    {
        length=L;
        breath=B;
    }

    public void area()
    {
        System.out.println("Area of rectangle: "+(length*breath));
    }

    public void perimetre()
    {
        System.out.println("Perimetre of rectangle: "+(2*(length+breath)));
    }

    public void resizing()
    {
        System.out.println("Enter the new dimensions");
        double l=sc.nextDouble();
        double b=sc.nextDouble();
        length=l;
        breath=b;
        area();
        perimetre();
    }

    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        Rectangle ob1=new Rectangle();
        System.out.println("Enter the dimensions");
        double l=sc.nextDouble();
        double b=sc.nextDouble();
        Rectangle ob2=new Rectangle(l);
        Rectangle ob3=new Rectangle(l,b);
        ob3.area();
        ob3.perimetre();
    }
}