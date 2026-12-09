 
// To create an interface, we use the interface keyword.
interface Demo
{
    void Display(); // → method declaration.
}

/*
     Q.  How to Implement an Interface?
    -->  We use the (implements) keyword. 
*/

class Hello implements Demo
{
    public void Display()
    {
        System.out.println("Hello World");
    }
}

class Interface
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();
        hobj.Display();
    }
} 

/*
   How does it work?
1. Demo is an interface.
2. Demo declares the Display() method.
3. Hello implements the Demo interface.
4. The Hello class provides the implementation of Display().
5. We create an object of Hello and call Display().

 */