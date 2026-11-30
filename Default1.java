/*
    A default method is a method inside an interface that has a 
    method body and uses the default keyword.

    Unlike abstract methods, a default method already has an implementation.
*/ 

interface Demo
{
    default void Display()
    {
        System.out.println("Default Display");
    }
}

class Hello implements Demo
{}

class Default1
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();

        hobj.Display();
    }
}