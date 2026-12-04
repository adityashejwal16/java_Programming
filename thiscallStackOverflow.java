
class Demo
{
    void Display()
    {
        System.out.println("Default Display");
        this.Show();
    }

    void Show()
    {
        System.out.println("Show Method");
        this.Display();
    }
}

class thiscallStackOverflow
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.Display();

    }
}

/*
    Display()
      |
      v
    Show()
     |
     v
   Display()
     |
     v
   Show()
     |
     v
   ... continues


    Eventually, the Java call stack runs out of space and throws:
    StackOverflowError

    This is an example of infinite recursion.
 */