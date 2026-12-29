import java.util.ArrayList;

class Arraylistint2
{
    public static void main(String A[]) 
    {
        ArrayList<Integer> Marks = new ArrayList<>();

        Marks.add(75);
        Marks.add(60);
        Marks.add(50);
        Marks.add(85);
        Marks.add(35);

        System.out.println("Student Marks: "+ Marks);

        int total = 0;

        for(int i = 0; i < Marks.size(); i++)
        {
            total = total + Marks.get(i);
        }

        System.out.println("Total Marks: "+ total);

        // Calculate Average
        double average = (double) total / Marks.size();

        System.out.println("Average: "+ average);

        // Find Highest Marks
        int highest = Marks.get(0);

        for(int i = 0; i < Marks.size(); i++)
        {
            if(Marks.get(i) > highest)
            {
                highest = Marks.get(i);
            }
        } 
        System.out.println("Highest Marks : "+ highest);
            
    }
}