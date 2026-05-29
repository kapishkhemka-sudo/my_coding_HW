package Loops.Worksheet_1;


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
        long i,c;
        for(i=1,c=1;c<10;c++,i*=c);
        System.out.println("\fFactorial of 10 is "+i);
    }
}