 

interface Demo
{
    void Display();
}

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