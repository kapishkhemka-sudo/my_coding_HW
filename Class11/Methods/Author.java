package Methods;


/**
 * Write a description of class Author here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Author
{
    String name, email, gender;
    public Author()
    {
        this("","","");
    }
    public Author(String n, String e, String g)
    {
        name=n;
        email=e;
        gender=g;
    }
    public void print()
    {
        System.out.println("Author name: "+name);
        System.out.println("Author email: "+email);
        System.out.println("Author gender: "+gender);
    }
}