package Project.Class11T1;
import java.util.*;

/**
 * Write a program to create a m x n array and store it's inputed number in a n x m array.
 * Eample:
 * Input: m=2,n=3
 *        2 7 8
 *        3 6 5 
 * Output: 2 7
 *         8 3 
 *         6 5
 */
public class TranscribeArray
{
    Scanner sc=new Scanner (System.in);
    int m,n,a[][],b[][];
    void input()
    {
        System.out.println("Enter the value of m");
        m=sc.nextInt();
        System.out.println("Enter the value of n");
        n=sc.nextInt();
        a=new int[m][n];
        System.out.println("Enter the matix");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
    }

    void Transcribe()
    {
        b=new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                b[i][j]=a[j][i];
            }
        }
    }

    void display()
    {
        System.out.println("Inputed Matrix");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("New Matrix");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        System.out.println("\f");
        TranscribeArray ob=new TranscribeArray();
        ob.input();
        ob.Transcribe();
        ob.display();
    }
}