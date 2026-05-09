import java.util.*;
class Hello{

    String userName;
    int pin;
    int Balance;
    int Withdraw;

    void Withdraw(int amount)
    {
        if(amount>=balance)
        {
            Balance = Balance-amount;
            System.out.println(Balance);
        }
    else
    {
        System.out.println("insufficient balance");
    }
    }
}   
class User
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        Hello obj=new Hello();
        obj.balance=250;
        System.out.println("enter the amount");
        int amount=sc.nextInt();
        obj.Withdraw(amount);
    }

}


