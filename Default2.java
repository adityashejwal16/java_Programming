/*
    A default method is a method inside an interface that has a 
    method body and uses the default keyword.

    Unlike abstract methods, a default method already has an implementation.
*/ 

interface Demo
{
    default void Display()
    {
        System.out.println("interface Display");
    }
}

// Deafult method override
class Hello implements Demo
{
    public void Display()
    {
        System.out.println("class Display");
    }
}

class Default2
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();

        hobj.Display();
    }
}
/*
  Q. Why were default methods introduced?
     Default methods were introduced in Java 8.

Imagine Java adds a new method to an existing interface. If every class implementing that interface had to implement the new method, existing code could break.

Default methods allow an interface to add a method with an implementation without forcing every existing implementing class to override it.

Remember: Default methods provide optional implementation to implementing classes.
 */