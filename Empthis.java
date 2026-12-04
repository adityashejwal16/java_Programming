class Employee
{
    int EmpId;
    String EmpName;
    double Salary;

    Employee(int EmpId, String EmpName, double Salary)
    {
        this.EmpId = EmpId;
        this.EmpName = EmpName;
        this.Salary = Salary;
    }

    void Display()
    {
        System.out.println("Employee ID: " + this.EmpId);
        System.out.println("Employee Name: " + this.EmpName);
        System.out.println("Salary: " + this.Salary);
        System.out.println();
    }
}

class Empthis
{
    public static void main(String A[])
    {
        Employee obj1 = new Employee(101, "Aditya", 25000.0);

        Employee obj2 = new Employee(102, "Rahul", 30000.0);

        obj1.Display();
        obj2.Display();
    }
}