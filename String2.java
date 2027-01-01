import java.util.Scanner;

class String2 
{
    public static void main(String A[])
    {
        String name = "";
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Your Name: ");
        name = sobj.nextLine();


        System.out.println("Your Name is: "+name);
    }
}