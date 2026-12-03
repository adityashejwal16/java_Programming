
// Compile-Time Polymorphism (Method Overloading)
//Different Number of Parameters

class Addition 
{
    void Add(int A, int B)
    {
        System.out.println("Addition : " + (A+B));
    }

    void Add(int A, int B, int C)
    {
        System.out.println("Addition : " + (A+B+C));
    }
}

class Poly1
{
    public static void main(String A[])
    {
        Addition aobj = new Addition();

        aobj.Add(10,20);
        aobj.Add(10,20,30);
    }
}