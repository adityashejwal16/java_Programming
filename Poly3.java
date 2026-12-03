
// Runtime Polymorphism (Method Overriding)
// Basic Method Overriding

class Animal
{
    void Sound()
    {
        System.out.println("Animal make sound");
    }
}

class Dog extends Animal
{
    void Sound()
    {
        System.out.println("Dog barking");
    }
}
class Poly3
{
    public static void main(String A[])
    {
         Animal aobj = new Dog();

         aobj.Sound();
        // aobj.Sound();
    }
}