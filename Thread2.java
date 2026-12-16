
class Aadi
{
    Aadi()
    {
        System.out.println("Inside Consrtuctor");
        String name = Thread.currentThread().getName();
        System.out.println("Name of current thread is "+ name);
    }
}

class Thread2
{
    public static void main(String A[])
    {
        Aadi aobj = new Aadi();
    }
}