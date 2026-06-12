import java.util.*;

/**
 * Write a description of class Binary_Conversions here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Binary_Conversions
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        Binary_Conversions ob=new Binary_Conversions();
        System.out.println("\fPress 1 Convert from decimal to binary");
        System.out.println("Press 2 Convert from binary to decimal ");
        System.out.println("Press 3 Convert from decimal to hexadecimal\nPress 4 Convert from hexadecimal to decimal\nPress 5 Convert from hexadecimal to binary");
        System.out.println("Press 6 Convert from binary to hexadecimal\nPress 7 Convert from binary to octal\nPress 8 Convert from octal to binary");
        System.out.println("Press 9 Convert from decimal to octal\nPress 10 Convert from octal to decimal\nPress 11 Convert from octal to hexadecimal");
        System.out.println("Press 12 Convert from hexadecimal to octal\nEnter your choice:");
        int ch=sc.nextInt();
        System.out.println("Enter the number");
        String n=sc.next();
        switch(ch)
        {
            case 1:
                String a=ob.DtB(n);
                ob.print(ch,a,n);
                break;
            case 2:
                String b=ob.BtD(n);
                ob.print(ch,b,n);
                break;
            case 3:
                String c=ob.DtH(n);
                ob.print(ch,c,n);
                break;
            case 4:
                String d=ob.HtD(n);
                ob.print(ch,d,n);
                break;
            case 5:
                String e=ob.HtB(n);
                ob.print(ch,e,n);
                break;
            case 6:
                String f=ob.BtH(n);
                ob.print(ch,f,n);
                break;
            case 7:
                String g=ob.BtO(n);
                ob.print(ch,g,n);
                break;
            case 8:
                String h=ob.OtB(n);
                ob.print(ch,h,n);
                break;
            case 9:
                String i=ob.DtO(n);
                ob.print(ch,i,n);
                break;
            case 10:
                String j=ob.OtD(n);
                ob.print(ch,j,n);
                break;
            case 11:
                String k=ob.OtH(n);
                ob.print(ch,k,n);
                break;
            case 12:
                String l=ob.HtO(n);
                ob.print(ch,l,n);
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }

    public String DtB(String n)
    { 
        String[] b=n.split("\\.");
        int d=b.length;
        int a[]=new int[d];
        for(int i=0;i<d;i++)
        {
            String c=b[i];
            a[i]=Integer.parseInt(c);
        }
        int c=a[0];
        String r="";
        while(c!=0)
        {
            int l=c%2;
            r+=l;
            c/=2;
        }
        StringBuffer x=new StringBuffer(r);
        x=x.reverse();
        String q=x.toString();
        if(d>1)
        {
            double co=(double)a[1];
            r="";
            for(int i=0;i<3;i++)
            {
                co*=0.2;
                int k=(int)co;
                r+=k;
                co-=k;
                co*=10;
            }
            q=q.concat(".").concat(r);
        }
        return(q);
    }

    public String BtD(String n)
    {
        String[] b=n.split("\\.");
        int d=b.length;
        int l1=b[0].length();
        double s=0;
        for(int i=l1-1,j=0;j<l1;i--,j++)
        {
            s+=(Double.parseDouble(Character.toString(b[0].charAt(j))))*Math.pow(2,i);
        }
        if(d>1)
        {
            int l2=b[1].length();
            for(int i=-1,j=0;j<l2;i--,j++)
            {
                s+=(Double.parseDouble(Character.toString(b[1].charAt(j))))*Math.pow(2,i);
            }
        }
        return(Double.toString(s));
    }

    public String DtH(String n)
    {
        String[] b=n.split("\\.");
        int d=b.length;
        int a[]=new int[d];
        for(int i=0;i<d;i++)
        {
            String c=b[i];
            a[i]=Integer.parseInt(c);
        }
        int c=a[0];
        String r="";
        while(c!=0)
        {
            int l=c%16;
            if(l<=9)
            {
                r+=l;
            }
            else
            {
                l+=55;
                r+=((char)l);
            }
            c/=16;
        }
        StringBuffer x=new StringBuffer(r);
        x=x.reverse();
                    r="";
        if(d>1)
        {
            double co=a[1]; 
            for(int i=0;i<3;i++)
            {
                co*=0.16;
                int k=(int)co;
                if(k<=9)
                {
                    r+=k;
                }
                else
                {
                    r+=((char)(k+55));
                }
                co-=k;
                co*=10;
            }
        }
        else
        {
            r="0";
        }
        String q=x.toString();
        q=q.concat(".").concat(r);
        return q;
    }

    public String HtD(String n)
    {
        String[] b=n.split("\\.");
        int d=b.length;
        int l1=b[0].length();
        double s=0;
        for(int i=l1-1,j=0;j<l1;i--,j++)
        {
            char x=b[0].charAt(j);
            int y=0;
            if((x=='1')||(x=='2')||(x=='3')||(x=='4')||(x=='5')||(x=='6')||(x=='7')||(x=='8')||(x=='9'))
            {
                y=Integer.parseInt(Character.toString(x));
            }
            else
            {
                y=(int)x;
                y-=55;
            }
            s+=((y*Math.pow(16,i)));
        }
        if(d>1)
        {
            int l2=b[1].length();
            for(int i=-1,j=0;j<l2;i--,j++)
            {
                char x=b[1].charAt(j);
                int y=0;
                if((x=='1')||(x=='2')||(x=='3')||(x=='4')||(x=='5')||(x=='6')||(x=='7')||(x=='8')||(x=='9'))
                {
                    y=Integer.parseInt(Character.toString(x));
                }
                else
                {
                    y=(int)x;
                    y-=55;
                }
                s+=((y*Math.pow(16,i)));
            }
        }
        return (Double.toString(s));
    }

    public String HtB(String n)
    {
        String x=HtD(n);
        String p=DtB(x);
        return p;
    }

    public String BtH(String n)
    {
        String x=BtD(n);
        String p=DtH(x);
        return p; 
    }

    public String BtO(String n)
    {
        String x=BtD(n);
        String p=DtO(x);
        return p;
    }

    public String OtB(String n)
    {
        String x=OtD(n);
        String p=DtB(x);
        return p;
    }

    public String DtO(String n)
    {
        String[] b=n.split("\\.");
        int d=b.length;
        int a[]=new int[d];
        for(int i=0;i<d;i++)
        {
            String c=b[i];
            a[i]=Integer.parseInt(c);
        }
        int c=a[0];
        String r="";
        while(c!=0)
        {
            int l=c%8;
            r+=l;
            c/=8;
        }
        StringBuffer x=new StringBuffer(r);
        x=x.reverse();
        r="";
        if(d>1)
        {
            double co=a[1]; 
            for(int i=0;i<3;i++)
            {
                co*=0.8;
                int k=(int)co;
                r+=k;
                co-=k;
                co*=10;
            }
        }
        else
        {
            r="0";
        }
        String q=x.toString();
        q=q.concat(".").concat(r);
        return q;
    }

    public String OtD(String n)
    { 
        String[] b=n.split("\\.");
        int d=b.length;
        int l1=b[0].length();
        double s=0;
        for(int i=l1-1,j=0;j<l1;i--,j++)
        {
            s+=(Double.parseDouble(Character.toString(b[0].charAt(j))))*Math.pow(8,i);
        }
        if(d>1)
        {
            int l2=b[1].length();
            for(int i=-1,j=0;j<l2;i--,j++)
            {
                s+=(Double.parseDouble(Character.toString(b[1].charAt(j))))*Math.pow(8,i);
            }
        }
        return(Double.toString(s));
    } 

    public String OtH(String n)
    {
        String x=OtD(n);
        String p=DtH(x);
        return p;
    }

    public String HtO(String n)
    {
        String x=HtD(n);
        String p=DtO(x);
        return p;
    }

    public void print(int c, String a, String p)
    {
        if(c==1)
        {
            System.out.println(p+ " in binary is "+ a);
        }
        else if(c==2)
        {
            System.out.println(p+ " in decimal is "+ a);
        }
        else if(c==3)
        {
            System.out.println(p+ " in hexadecimal is "+ a);
        }
        else if(c==4)
        {
            System.out.println(p+ " in decimal is "+ a);
        }
        else if (c==5)
        {
            System.out.println(p+ " in binary is "+ a);
        }
        else if(c==6)
        {
            System.out.println(p+ " in hexadecimal is "+ a);
        }
        else if(c==7)
        {
            System.out.println(p+ " in octal is "+ a);
        }
        else if(c==8)
        {
            System.out.println(p+ " in binary is "+ a);
        }
        else if (c==9)
        {
            System.out.println(p+ " in octal is "+ a);
        }
        else if (c==10)
        {
            System.out.println(p+ " in decimal is"+ a);
        }
        else if (c==11)
        {
            System.out.println(p+ " in hexadecimal is"+ a);
        }
        else
        {
            System.out.println(p+ " in octal is "+ a);
        }
    }//Program for all conversions
}