import java.util.Scanner;

public class TorchLight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean light=false;
        int brightness=0;
        System.out.println("enter the choice:\n1.Turn on\n2.Turn off\n3.Exit");
        int choice=sc.nextInt();
        while(light){
        switch(choice){
            case 1:
                System.out.println("enter the brightness ");
                int n=sc.nextInt();
                if(brightness>=0 && brightness<=75)
                    {
                    brightness+=brightness;
                    System.out.println(brightness);
                }
                else
                    {
                        System.out.println("not for the brightness");
                    }
                    break;
            case 2:

                
        }}

    }
    
}
