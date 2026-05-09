/*class Main{
    private int balance=1000;
    public int getBalance()
    {
        return balance;
    }
}  class Hello{

    public static void main(String[] args) 
    {
        Main obj = new Main();
        System.out.println(obj.getBalance());
          
    }
}
    */

/*class car{
    car(){
        System.out.println("car");
    }
    car(String brand){
        System.out.println(brand);
    }
}
class Bike extends car{
    Bike(){
        super("suzuki");
        System.out.println("Bike");
    }
    Bike(String brand){
        System.out.println(brand);
    }
}
class Hello{
    public static void main(String[] args) {
        Bike bike=new Bike();
    }
}*/
/*class Animal{
    void display(){

        System.out.println("I am a dog");
    }
}
class Cat extends Animal{ 
    void display(){
       
        System.out.println("I am a Cat");
    }
}
class Hello{
    public static void main(String[] args) {
       Cat obj=new Cat();
       obj.display();
       
    }
}*/
class Dad{
    void Bike(){
        System.out.println("royal");
    }
    void Mobile(){
        System.out.println("nokia");
    }
}
class You extends Dad{
    void Bike(){
        super.Bike();
        System.out.println("rx100");
    }
}
class Hello{
    public static void main(String[] args) {
        You obj=new You();

        obj.Bike();



}}


