/*
public class Candy {
    public static void main(String[] args) {
        String s1=new String("candy");
        String s2=s1.intern();
        System.out.println(s1==s2);

    }
}*/
/*class Candy{
    public static void main(String[] args) {
        int arr[]={10,20,30};
        int b=0;
        try{
            System.out.println(arr[2]/b);
        }
        catch(ArithmeticException exception){
            System.out.println("cannot divible by zero");
        }
    }
}
    */



 
/*import java.util.*;
class Candy 
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("enter the array element");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the number");
        int n=sc.nextInt();
try
{
    System.out.println(arr[2]/n);
}
catch(ArrayIndexOutOfBoundsException e){
    System.out.println("array index bound error");
}
catch(ArithmeticException e)
{
    System.out.println("YOU CANNOT DIVIBLE BY ZERO");
} 
System.out.println("this is my last line");
}
}*/


/*class Candy{
    public static void main(String[] args) {
        String str="java";
        for(int i=str.length()-1;i>=0;i--)
        {
            System.out.println(str.charAt(i));
        }
        
    }
}*/
/*class Candy{
    public static void main(String[] args) {
        try{
            int age=17;
            if(age<18){
                throw new ArithmeticException("you are under 18.so,yor not eligible to vote");
            }
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());

        }
    }
}*/
  
/*class IlleglageException extends Exception{
    public IlleglageException(String str)
    {
        super(str);
    }
}

//throws -the method throw the main methods exception
//therow-the user end the exception
class Candy{
    static void CheckAge(int age) throws IlleglageException
    {
        if(age<18)
            {
                throw new IlleglageException("you are under 18.so,yor not eligible to vote");
            }
        }
    public static void main(String[] args) 
    {
        try{
             CheckAge(17);
           
        }
        catch(IlleglageException e)
        {
            System.out.println(e.getMessage());

        }
    }
}*/

class Animal{
    void makesound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    String name="royal";
    void playWithToys(){
        System.out.println("happy happy");
    }
    void sound(){
        super.makesound();
        System.out.println("barks....");
    }
}
    class Candy{
        public static void main(String[] args) {
            Animal dog=new Dog();
            Dog d=(Dog)dog;
            d.sound();
        }
    }

