
interface Calculator
{
    static int Addition(int A, int B)
    {
        return A + B;
    }
}

class Aadi implements Calculator
{}

class Static2
{
    public static void main(String A[])
    {
        int Result = 0;

        Result = Calculator.Addition(10,20);
        System.out.println(Result);

    }
}