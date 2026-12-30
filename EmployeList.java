import java.util.ArrayList;

class EmployeList
{
    public static void main(String A[])
    {
        ArrayList<String> Emp = new ArrayList<>();

        Emp.add("Aadi");
        Emp.add("Pooja");
        Emp.add("Mahesh");
        Emp.add("Sagar");
        Emp.add("Ganesh");

        Emp.set(0, "Aditya");
        Emp.set(4, "Sahil");

        Emp.remove(0);
        Emp.remove(3);

        int i = 0;
        for(i = 0; i < Emp.size(); i++)
        {
            System.out.println(Emp.get(i));
        }
        System.out.println("Last Element is: " +Emp.get(2));
    }
}