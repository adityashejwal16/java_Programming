
class Base
{
    public int i = 10;
    private int j = 20;
    protected int k = 30;

    int ans = 0; // instance variable

    Base()
    {
        ans = i + j;
        ans = k;
        ans = k + j;
    }

    void Display()
    {
       System.out.println("Addition is : " + ans);
    }
}

class Derived extends Base
{
    // j is not access in child bcz its private
    Derived()
    {
        ans = i + k;
        System.out.println("in child Addition is : " + ans);
    }
}

class AccessSpecifire2
{
    public static void main(String A[])
    {
        Derived dobj = new Derived();
        Base boj = new Base(); 

        boj.Display();
    

    }
}