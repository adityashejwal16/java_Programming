import java.util.ArrayList;

class Arraylistint
{
    public static void main(String A[]) 
    {
        ArrayList<Integer> No = new ArrayList<>();

        No.add(10);
        No.add(20);
        No.add(30);
        No.add(40);
        No.add(50);

        No.get(1);
        No.set(1, 25);   // Change element 20 to 25

        System.out.println(No);

        System.out.println("Size of No: "+ No.size());
            
    }
}