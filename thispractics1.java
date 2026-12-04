
class Demo
{
    int b = 30;

    void gun()
    {
       System.out.println(this.b);
    }

}

class thispractics1
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.gun();

    }
}