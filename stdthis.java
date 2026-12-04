
class Accept
{
    int RollNo = 0;
    String Name = "";

    Accept(int RollNo, String Name)
    {
        this.RollNo = RollNo;
        this.Name = Name;
    }

    void Display()
    {
     //   this.Accept();
        System.out.println("Student RollNo : "+ this.RollNo);
        System.out.println("Student Name : "+ this.Name);
        System.out.println();
    }
}

class stdthis
{
    public static void main(String A[])
    {
        Accept sobj1 = new Accept(101, "Aditya");
        Accept sobj2 = new Accept(102, "Rahul");

        sobj1.Display();
        sobj2.Display();
    }
}