
class AadiX extends Thread
{
    public void run()
    {
        System.out.println("inside run method of "+Thread.currentThread().getName());
    }
}

class Threaduserdefinedjoin1
{
    public static void main(String A[])
    {
        System.out.println("Inside main method");


        AadiX dobj1 = new AadiX();
        AadiX dobj2 = new AadiX();

        dobj1.setName("First");
        dobj2.setName("Secound");

        dobj1.start();
        dobj2.start();

        System.out.println("End of main thread");       
    }
}