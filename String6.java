
class String6
{
    public static void main(String A[])
    {
        // Concatenation

        String firstname = "Jay";
        String lastname = "Ganesh";
        String fullname = "";

        fullname = firstname + " " + lastname;  // IMP

        System.out.println(fullname.length());

        //charAt
        // in fullname 1 1 character show

        for(int i = 0; i < fullname.length(); i++)
        {
            System.out.println(fullname.charAt(i));
        }
        
    }
}