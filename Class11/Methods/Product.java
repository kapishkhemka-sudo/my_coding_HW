package Methods;

/**
 * Write a description of class Product here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Product 
{
    long id;
    String name;
    int quantity;
    double price;
    public Product()
    {
        this(0L,"",0,0.0);
    }

    public Product(long Id, String n, int q, double p)
    {
        id=Id;
        name=n;
        quantity=q;
        price=p;
    }
    public double value()
    {
        return(quantity*price);
    }
}