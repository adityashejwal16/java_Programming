
class Calculator
{
    void Add(int A, int B)
    {
        System.out.println("Addition: " +(A+B));
    }

    void Add(int A, int B, int C)
    {
        System.out.println("Addition: " +(A+B+C));
    }

    void Add(double A, double B)
    {
        System.out.println("Addition: " +(A+B));
    }
}

class Poly4
{
    public static void main(String A[])
    {
        Calculator cobj = new Calculator();

        cobj.Add(10,20);
        cobj.Add(10,20,30);
        cobj.Add(20.0,11.0);
    }
}