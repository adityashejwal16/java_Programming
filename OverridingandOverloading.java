
class Demo
{
    public void fun()
    {
        System.out.println("its parents method");
    }

    void Display()
    {
        System.out.println("its Parents class Overloading Method");
    }
}

class Chaild extends Demo
{
     // Override
    public void fun()
    {
        System.out.println("its child class method");
    }

    // Overloading
    void Display(int a)
    {
        System.out.println("its chaild class Overloading Method : "+a);
    }

}

class OverridingandOverloading
{
    public static void main(String A[])
    {
        Chaild cobj = new Chaild();
        
        cobj.fun();
        cobj.Display(10);
    }
}