
class Demo
{
    public int i = 0;           // 11
    public static int j = 0;

    static 
    {
        j = 21;
    }

    public Demo()
    {
        System.out.println("Inside Default Constructor");
        this.i = 11;
    }

    public Demo(int a)
    {
        this();
        System.out.println("inside parameterised constructor");
    }

    public void Display()
    {
        System.out.println("Inside Display "+this.i);
    }
}


class thispractics
{
    public static void main(String A[])
    {
       Demo dobj = new Demo(51);

       dobj.Display();
    }
}