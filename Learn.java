/*import java.util.Scanner;

class User{
    String customerName;
    int PinNo;
    
    User(String customerName,int pinNo)
    {
        this.customerName=customerName;
        this.PinNo=pinNo;
        System.out.println(customerName);
        System.out.println(pinNo);
    }
} 
class ATM extends User{
    int Checkbalance;
    ATM(String customerName,int pinNo,int Checkbalance)
    {
        super(customerName,pinNo);
        this.Checkbalance=Checkbalance;
        System.out.println(Checkbalance);

    }
    boolean valid(String customerName ,int PinNo){
        if(this.customerName.equals(customerName)&& this.PinNo==PinNo){
            return true;
        }
        else{
            return false;
        }
    }
      
}

public class Learn { 
    public static void main(String[] args) 
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the username");
    String customerName=sc.next();
    System.out.println("enter the pinNo");
    int PinNo=sc.nextInt();
    boolean crt = obj.valid(customerName,PinNo);
    if(crt){
        System.out.println("your account details is correct");
        }
        else{
        System.out.println("your account details is wrong");
        }
        ATM obj =new ATM("hema", 111, 1000);

    }
}*/

/*@FunctionalInterface
interface A{
    void show();
}
class Learn {                                         //interface types -> function interface;
    public static void main(String[] args) {
        A obj=new A(){
            public void show(){                        //anonymous class -> A class without name
                System.out.println("hello java");
            }
        };
        obj.show();
    }   
}  */

/*interface A {
    void show();   
}
class Learm{
    public static void main(String[] args) {
        A obj =()->System.out.println("hello ");
        obj.show();
    }
}*/

interface A
{
    int add(int a,int b);
}
interface B{
    int add(int c,int b);
}
class Learn{
    public static void main(String[] args) {     //lambta expression;
        A obj=(a,b)->a%b;
        B obj1=(c,d)->c*d;
        System.out.println(obj.add(4,6));
        System.out.println(obj1.add(10,2));
    }
}
 
        
        


