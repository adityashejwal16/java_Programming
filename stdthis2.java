
class Student
{
    int RollNo = 0;
    String Name = "";

    Student()
    {
        this(101, "Aditya");
    }

    Student(int RollNo, String Name)
    {
        this.RollNo = RollNo;
        this.Name = Name;
    }

    void Display()
    {
        System.out.println("Student RollNo :"+ this.RollNo);
        System.out.println("Student Name :"+ this.Name);
    }
}

class stdthis2
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Display();
    }
}