/*

Typecasting means converting one data type into another data type.

In simple words, when we convert a variable from one data type to another, it is called Typecasting.

Java supports two types of typecasting:
1. Implicit Typecasting (Widening)
2. Explicit Typecasting (Narrowing)

*/
/*

1. Implicit Typecasting (Widening)

When Java automatically converts a smaller data type 
into a larger data type, it is called Implicit Typecasting.

*/
class Typecasting1
{
    public static void main(String A[])
    {
        int i = 20;

        float f = i;

        System.out.println(f);  //10.0
    }
}

/*
 Some widening conversions:
 byte → short → int → long → float → double
 */