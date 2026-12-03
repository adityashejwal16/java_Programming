
// Different Data Types
//Compile-Time Polymorphism

class Display
{
    void show(int A)
    {
        System.out.println("Interger: "+ A);
    }

    void show(double A)
    {
        System.out.println("Double : "+ A);
    }

    void show(String A)
    {
        System.out.println("Stirng : " + A);
    }
}

class Poly2
{
    public static void main(String A[])
    {
        Display a = new Display();

        a.show(10);
        a.show(10.2);
        a.show("hellojava");
    }
}