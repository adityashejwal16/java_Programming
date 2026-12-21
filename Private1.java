
/*
    Private Method
   
A private method inside an interface is a method used internally by the interface to reuse code.
Private interface methods were introduced in Java 9.

Why do we need private methods?

 Suppose an interface contains two default methods. Both methods need to perform the same operation.
Without a private method, we might duplicate the code.

With a private method, we can reuse the implementation.


Q. Why use private methods?

-  Avoid code duplication.
-  Reuse common logic.
-  Keep implementation details hidden.
-  Make default and static methods cleaner.
 */

interface Demo
{
    default void Display()
    {
        Fun();
        System.out.println("Display Fun method");
    }

    default void Show()
    {
        Fun();
        System.out.println("Show fun method");
    }

    private void Fun()
    {
        System.out.println("its common Operation");
    }
}

class Aadi implements Demo
{}

class Private1
{
    public static void main(String A[])
    {
       Aadi aobj = new Aadi();

       aobj.Display();
       aobj.Show();
    }
}