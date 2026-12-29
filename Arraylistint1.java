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

        for(int i = 0; i < No.size(); i++)
        {
            System.out.println(No.get(i));
        }
        
            
    }
}