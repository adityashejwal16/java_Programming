
class Engin
{
    public void gun()
    {
        System.out.println("Start engin");
    }
}

class Car
{
    Engin obj; // thats  called Composition

    public Car()
    {
        obj = new Engin();
        System.out.println("Start Car");
    }
}

class Composition
{
    public static void main(String A[])
    {
        Car cobj = new Car();

        cobj.obj.gun();       
    }
}