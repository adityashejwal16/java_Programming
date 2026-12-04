
class BankAccount
{
    int AccountNo = 0;
    String AccountHolder = " ";
    double Balance = 0;

    BankAccount(int AccountNo, String AccountHolder, double Balance)
    {
        this.AccountNo = AccountNo;
        this.AccountHolder = AccountHolder;
        this.Balance = Balance;
    }

    void Display()
    {
        System.out.println("Account Number : "+ this.AccountNo);
        System.out.println("Account Holder : "+ this.AccountHolder);
        System.out.println("Account Balance : "+ this.Balance);
        System.out.println();
    }
}

class Bankthis
{
    public static void main(String A[])
    {
        BankAccount bobj1 = new BankAccount(1001, "Aditya", 50000.0);
        BankAccount bobj2 = new BankAccount(1002, "Rahul", 75000.0);

        bobj1.Display();
        bobj2.Display();
        
    }
}

/*
Remember:
- Constructor name must be the same as the class name.
- A constructor does not have any return type, not even void.
- A constructor is automatically called when you create an object using new.
 */