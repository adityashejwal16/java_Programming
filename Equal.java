

class Equal
{
    public static void main(String A[])
    {
        String s1 = new String("Aadi");
        String s2 = new String("adi");  // error

        // bcz logical obj are differnt parameter

        System.out.println(s1.equals(s2));
    }
}