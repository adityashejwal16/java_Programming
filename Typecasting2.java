
/*

2. Explicit Typecasting (Narrowing)

When we manually convert a larger data type into
a smaller data type, it is called Explicit Typecasting.

*/
class Typecasting2
{
    public static void main(String A[])
    {
        double d = 20.75; //double d = 10.75; →  Stores a decimal value.

        int i = (int)d; //(int)d →  Manually converts double into int.
        //- Decimal portion .75 is removed.
        //Here, we use (int) to perform explicit typecasting

        System.out.println(i);  //20
    }
}