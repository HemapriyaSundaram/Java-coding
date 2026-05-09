
 /*class main{
        public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String username;
        int PinNO;
        int Balance;
        }
         System.out.println(username);
        System.out.println(PinNO);
        System.out.println(Balance);
    }

 */
/* class Bank{ S
    String username="hema";
    int pinNo=123;
    int Balance=3000;
    public void display()
    {
        System.out.println(username);
        System.out.println(pinNo);
        System.out.println(Balance);
    }
 }*/

import java.util.*;
class Main{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
        System.out.println("enter the username");
        String userName=sc.next();
        System.out.println("enter the pinNo");
        int pinNo=sc.nextInt();
        Bank user=new Bank();
        user.userName="hema";
        user.setPinNo(111);
        user.getBalance(1000);
        boolean crt=user.valid(userName,pinNo);
        if(crt){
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
                        user.deposit(amt);
                        user.Checkbalance();
                        break;
                    case 2:
                        System.out.println("enter the withdraw amount :");
                        int w= sc.nextInt();
                        user.Withdraw(w);
                        user.Checkbalance();
                        break;
                    case 3:
                        System.out.println();
                        user.Checkbalance();
                        break;
                    case 4:
                        input = false;
                        break;
                    default:
                        System.out.println("Invalid input");
                }
                }
                
            }
            else
            {
            System.out.println("your account details is wrong");
            }
        }
    }

class Bank{
    String userName;
    private int PinNo;
    private int Balance;

    public void getBalance(int Balance){
        this.Balance=Balance;
    }
    void setPinNo(int PinNo){
        this.PinNo=PinNo;
    }
    boolean valid(String userName,int PinNo) {
        if(this.userName.equals(userName) && this.PinNo==PinNo)
        {
            return true;
        }
        return false;
    }
    void deposit(int amt)
    {
        Balance=Balance+amt;
    }
    void Checkbalance(){
        System.out.println(Balance);
    }
    void Withdraw(int w)
    {
        if(w<=Balance)
        {
            Balance=Balance-w;
            System.out.println("withdraw amount :" + w);
        }
        else{
            System.out.println("insufficient balance");
        }
        
    }

}
