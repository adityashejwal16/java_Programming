
class Demo
{
    public void fun()
    {
        System.out.println("its parents method");
    }
}

class Chaild extends Demo
{
     // Override
    public void fun()
    {
        System.out.println("its child class method");
    }

}

class Overriding
{
    public static void main(String A[])
    {
        Chaild cobj = new Chaild();
        cobj.fun();
    }
}