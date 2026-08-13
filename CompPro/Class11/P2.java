import java.util.*;
/**
 * Write a description of class P2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P2
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the values");
        int x1=sc.nextInt();
        int v1=sc.nextInt();
        int x2=sc.nextInt();
        int v2=sc.nextInt();
        int c1=0,c2=0;
        for(;;)
        {
            if(x1<x2)
            {
                x1+=v1;
                c1++;
            }
            else if(x2<x1)
            {
                x2+=v2;
                c2++;
            }
            if(x1==x2)
            {
                if(c1==c2)
                {
                    System.out.println("Yes");
                    System.exit(0);
                }
                else
                {
                    c1+=v2;
                    c2+=v1;
                    if(c1==c2)
                    {
                        System.out.println("Yes");
                        System.exit(0);
                    }
                    else
                    {
                        System.out.println("No");
                        System.exit(0);
                    }
                }
            }

        }
    }
}