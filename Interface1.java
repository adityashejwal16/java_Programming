 /*
    > Multiple Inheritance Using Interface

    > Java doesn't support multiple inheritance through classes, 
      but it supports multiple inheritance through interfaces.
 */

interface Animal1
{
    void dog();
}

interface Animal2
{
    void cat();
}

class Demo implements Animal1, Animal2
{
    public void dog()
    {
        System.out.println("Dog is Barking");
    }

    public void cat()
    {
        System.out.println("Cat is sleeping");
    }
}

class Interface1
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.dog();
        dobj.cat();
    }
}