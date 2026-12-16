
class ArrayL
{
    public static void main(String A[])
    {
        int[] arr = {4, 1, 2, 1, 2};

        int result = 0;

        for(int num : arr)
        {
            result ^= num;
        }

        System.out.println("Unique element: "+ result);
    }
}