
class Base
{
    public int i = 10;
    private int j = 20;
    protected int k = 30;

    Base()
    {
        int ans = 0;   //local varible

        ans = i + j;
        ans = k;
        ans = k + j;

    }

    void Display()
    {
        System.out.println("Addition is : " + ans);  // Erro Bcz ans in local variable
    }
}

class Derived extends Base
{}

class AccessSpecifire1
{
    public static void main(String A[])
    {
        Base boj = new Base();

        boj.Display();

    }
}