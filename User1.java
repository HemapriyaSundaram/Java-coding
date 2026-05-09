import java.util.*;
 class User{
    String customerName;
    int pinNo;
    User(String customerName,int pinNo)
    {
        this.customerName=customerName;
        this.pinNo=pinNo;
    }
} 
class ATM extends User{
    int Checkbalance;
    ATM(String customerName,int pinNo,int Checkbalance)
    {
        super(customerName,pinNo);
        this.Checkbalance=Checkbalance;
    }
    boolean valid(String customerName,int PinNo) {
        if(this.customerName.equals(customerName) && this.pinNo==PinNo)
        {
            return true;
        }
        return false;
    }
    void deposit(int amt)
    {
        Checkbalance=Checkbalance+amt;
    }
    void Checkbalance(){
        System.out.println(Checkbalance);
    }
    void Withdraw(int w)
    {
        if(w<=Checkbalance)
        {
            Checkbalance=Checkbalance-w;
            System.out.println("withdraw amount :" + w);
        }
        
        else
            {
            System.out.println("insufficient balance");
        }
    }
    void transfer(int amt , ATM User)
    {
        User.Checkbalance+=amt;
        Checkbalance-=amt;
        System.out.println(User.Checkbalance);
        System.out.println(Checkbalance);
 
        }
        
    }
public class User1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SBIBank bank=new SBIBank();
        bank.deposit(1000);
        ATM obj=new ATM("hema",111,10000);
        ATM hema=new ATM("priya",1112,10000);
        obj.transfer(500,hema);
        System.out.println("Enter the customerName");
        String customerName=sc.next();
        System.out.println("enter the pinNo");
        int PinNo=sc.nextInt();
        boolean crt=obj.valid(customerName,PinNo);
        if(crt)
            {
            System.out.println("your account details is correct");
            boolean input=true;
            while(input)
            {
                System.out.println("Enter the choice(1-4):\n1.Deposit\n2.Withdraw\n3.Check Balance\n4.Exit");
                int choice=sc.nextInt();
                switch(choice)
                {
                    case 1:
                        System.out.println("enter the amount");
                        int amt=sc.nextInt();
                        obj.deposit(amt);
                        obj.Checkbalance();
                        break;
                    case 2:
                        System.out.println("enter the withdraw amount :");
                        int w= sc.nextInt();
                        obj.Withdraw(w);
                        obj.Checkbalance();
                        break;
                    case 3:
                        System.out.println();
                        obj.Checkbalance();
                        break;
                           
                    case 4:
                        input = false;
                        break;
                    default:
                        System.out.println("Invalid input");
                }
                }
                
            }
            
            else{
            System.out.println("your account details is wrong");
        }
    }
        
}
