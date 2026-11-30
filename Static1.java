
interface Demo
{
    static void Display()
    {
        System.out.println("Static method");
    }
}

class Hello implements Demo
{

}

class Static1
{
    public static void main(String A[])
    {
        Demo.Display();

        /*
         We call the method using the interface name.
         We don't need to create an object. 
         */
    }
}

/*
   Q. Can we call it using the implementing class?
   Hello.Display();

Ans-->  ❌ No. This is not allowed because 
        interface static methods are not inherited by implementing classes.

        Use:
            Demo.Display();

Q.  Can we override a static interface method?
--> No. Static methods are not overridden in the usual polymorphic sense.

    An implementing class can declare its own 
    static method with the same signature, but that is a separate method, not an override.


Q.   Why use static methods in interfaces?
     They are useful for utility methods related to the interface.

For example:
        interface Calculator
    {
       static int Add(int A, int B)
        {
          return A + B;
        }
    }

   Usage:
   int Result = Calculator.Add(10, 20);
   System.out.println(Result);

   Output:
         30

    Remember: Static methods belong to the interface and are called using the interface name.
 */