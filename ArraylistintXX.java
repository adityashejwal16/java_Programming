import java.util.ArrayList;

class ArraylistintX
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
        No.set(1, 25); 

        //No.remove(3);
        No.remove(Integer.valueOf(25)); // Remove the perticuler value

        System.out.println(No);

        System.out.println(No.contains(40)); // If element present the Output:- true then No element O/P:- false

        System.out.println("Size of No: "+ No.size()); // Nnumber of element
            
    }
}