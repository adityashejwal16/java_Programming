
class Student
{
    int RollNo = 0;
    String Name = "";

    void Accept(int RollNo, String Name)
    {
        this.RollNo = RollNo;
        this.Name = Name;
        System.out.println("Student RollNo : "+ this.RollNo);
        System.out.println("Student Name : "+ this.Name);
        System.out.println();
    }

    void Display(int RollNo, String Name)
    {
        this.Accept(RollNo, Name);
        
    }
}

class stdthis1
{
    public static void main(String A[])
    {
        Student sobj1 = new Student();
        Student sobj2 = new Student();

        sobj1.Display(101, "Aditya");
        sobj2.Display(102, "Rahul");
    }
}

/*
   Interview Knowledge
Remember these three uses:
1. this.variable – Access current object's instance variable.
2. this.method() – Call current object's method.
3. this() – Call another constructor of the same class.
 */