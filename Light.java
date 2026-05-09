import java.util.*;
class torchlight{
    
    void increase(int incre,int brightness){
        brightness+=incre;
    }
    void decrease(int decre,int brightness){
        brightness-=decre;
    }
}
public class Light {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        torchlight obj=new torchlight();
        boolean valid=true;
        while(valid){
            System.out.println("give options to make any performance.\nOptions\n1.ON\n2.OFF\n3.Exit");
            boolean torch=false;
            int input=sc.nextInt();
            int brightness=0;
            switch (input) {
                case 1:
                    torch=true;
                    System.out.println("The torch s been ON now");
                    System.out.println("Now you can Increase your brightness or Decrease yourbrightness.\n Options\n1.Increase\n2.Decrease");
                    int bright=sc.nextInt();
                    if (bright==1){
                        while(true){
                            System.out.print("enter the brightness to increase from 0 to 100:");
                        int incre=sc.nextInt();
                        if (incre>=0 && incre<=100){
                             obj.increase(incre,brightness);
                             break;
                        }
                        else{
                            System.out.println("your input to decrese brightness is invalid...");
                        }
                        }
                       
                    }
                    else if(bright==2){
                        while(true){
                            System.out.print("enter the brightness to decrease from 0 to 100:");
                        int decre=sc.nextInt();
                        if (decre>=0 && decre<=100){
                            obj.decrease(decre, brightness);
                            break;
                        }
                        else{
                            System.out.println("your input to decrese brightness is invalid...");
                        }
                        }
                        
                    }
                    break;
                case 2:
                    torch=false;
                    break;
                case 3:
                    valid=false;
                    break;
                default:
                    System.out.println("the given input is invalid...");
            }
        }  
    }   
}
