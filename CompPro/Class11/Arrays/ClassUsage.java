package Arrays;
import java.util.*;


/**
 * Write a description of class ClassUsage here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ClassUsage
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        Random ob=new Random();
        int a[]=new int[10],b[]=new int[10];
        for(int i=0;i<10;i++)
        {
            a[i]=ob.nextInt(1,70);
        }
        b=Arrays.copyOf(a, 10); 
        Arrays.sort(a);
        for(int i=0;i<10;i++)
        {
           System.out.println(a[i]+" "+b[i]);            
        }
    }
}