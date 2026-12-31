import java.util.LinkedList;

class Linkedlist1
{
    public static void main(String A[]) 
    {
        LinkedList<String> Emp = new LinkedList<>();

        // Adding Employee
        Emp.add("Aadi");
        Emp.add("Pooja");
        Emp.add("Mahesh");
        Emp.add("Sagar");
        Emp.add("Ganesh");

        System.out.println("Employes List:");

        for(int i = 0; i < Emp.size(); i++)
        {
            System.out.println(Emp.get(i));
        }   

        // First and last Employee
        System.out.println("First Employe: "+ Emp.getFirst());
        System.out.println("last Employe: "+ Emp.getLast());

        // Adding at begging and end

        Emp.addFirst("Aditya");
        Emp.addLast("Sahil");

        System.out.println("After Adding: "+ Emp);

        // Removing first and last
        Emp.removeFirst();
        Emp.removeLast();

        System.out.println("Final Employe List: ");

        for(int i = 0; i < Emp.size(); i++)
        {
            System.out.println(Emp.get(i));
        }
    }
}