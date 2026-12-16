
final class Base
{
    public void fun()
    {
        System.out.println("inside base fun");
    }
}

class Derived
{
    public Base bobj; // Composition 

    public Derived()
    {
        bobj = new Base();
    }
}

class FinalclassP2
{
    public static void main(String A[])
    {
        Derived dobj = new Derived();

        dobj.bobj.fun();
    }
}