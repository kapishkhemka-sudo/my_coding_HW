import java.util.*;
/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P1
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the variables");
        int h1=sc.nextInt();
        int m1=sc.nextInt();
        int h2=sc.nextInt();
        int m2=sc.nextInt();
        int k=sc.nextInt();
        int t1=h1*60+m1;
        int t2=h2*60+m2;
        System.out.println(Math.abs(t2-(t1+(k*60))));
    }
}