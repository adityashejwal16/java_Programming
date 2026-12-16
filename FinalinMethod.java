
class Base
{
    public void Base()  //Defination
    {}
    public void gun()  // Defination
    {}
}

class Derived extends Base
{
    public void run()  // Defination
    {}

    public void gun()  // Overrinding
    {}
}

class FinalinMethod
{
    public static void main(String A[])
    {
        Base dobj = new Derived(); // Upcasting 
    }
}