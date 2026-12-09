
class Super
{
    int i = 0; // Non-Static characteristick

    Super(int A)   // constructor
    {
        System.out.println("Inside Constructor");
        this.i = A+1;
    }

    public void Display()
    {
        System.out.println("Inside Display");
    }
}

class Hey extends Super
{
    public int i;

    public Hey(int b)
    {
        super(b);  // first use
        System.out.println("Inside Hey contructor");
        this.i = b;
    }

    public void Display()
    {
        int i = 0;

        System.out.println("Inside Display : "+i);
        System.out.println("Inside Display : "+this.i);
        System.out.println("Inside Display : "+super.i);
    }
}

class Super1
{
    public static void main(String A[])
    {
        Hey hobj = new Hey(21);
        hobj.Display();
    }
}