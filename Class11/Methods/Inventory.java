package Methods;
import java.util.*;

/**
 * Write a description of class Inventory here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Inventory
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter no. of products");
        int c=sc.nextInt();
        Product ob1=new Product();
        double v[]=new double[c];
        long d[]=new long[c];
        String n[]=new String[c];
        int q[]=new int[c];
        double p[]=new double[c];
        double t=0;
        for(int i=0;i<c;i++)
        {
            System.out.println("Enter the product id,name, quantity and price");
            d[i]=sc.nextLong();
            n[i]=sc.nextLine();
            q[i]=sc.nextInt();
            p[i]=sc.nextDouble();
            Product ob2=new Product(d[i],n[i],q[i],p[i]);
            v[i]=ob2.value();
            t+=v[i];
        }
        for(int i=0;i<c;i++)
        {
            System.out.println("Product id: "+ d[i]);
            System.out.println("Product name: "+n[i]);
            System.out.println("Product Quantity: "+q[i]);
            System.out.println("Product price: "+p[i]);
            System.out.println("Total Product Value: "+v[i]);
        }
        System.out.println("Total produt value: "+ t);

    }
}