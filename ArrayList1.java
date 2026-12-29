import java.util.ArrayList;

class ArrayList1
{
    public static void main(String A[])
    {
        ArrayList<String> names = new ArrayList<>();

        names.add("Aadi");
        names.add("Pooja");
        names.add("Ganesh");
        names.add("Rohit");
        names.add("Aditya");

        System.out.println(names);

        System.out.println("Size : "+ names.size());
    }
}