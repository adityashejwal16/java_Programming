/*
Q. Constants (Variables)
Variables declared inside an interface are automatically:
- public
- static
- final
 */

interface Demo
{
    int VALUE = 100;
}

class Aadi implements Demo
{}

class Constants
{
    public static void main(String A[])
    {
       System.out.println(Demo.VALUE);
    }
}

/*
   What does public static final mean?
 
 > public
     The variable can be accessed from anywhere where the interface is accessible.
>  static
     The variable belongs to the interface itself, not to an individual object.

    We access it using:
     Demo.VALUE

>  final
The variable cannot be reassigned after initialization.
 */