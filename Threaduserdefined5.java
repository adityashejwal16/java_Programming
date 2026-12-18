
class AadiX extends Thread
{
    public void run()
    {
        System.out.println("inside run method");
    }
}

class Threaduserdefined5
{
    public static void main(String A[])
    {
        AadiX dobj1 = new AadiX();
        dobj1.start();       
    }
}