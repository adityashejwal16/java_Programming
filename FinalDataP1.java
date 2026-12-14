
class Demo
{
    public int i = 0;
    final public int j;

    public Demo()
    {
        this.i = 11;
        this.j = 21;
    }
}


class FinalDataP1
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        System.out.println(dobj.i);
        System.out.println(dobj.j);

        dobj.i++;
        dobj.j++; // bcz j define as a final then j cant modify
    }
}