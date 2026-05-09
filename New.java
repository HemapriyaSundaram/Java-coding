class Chocolate{
    String typeOfChocolate;
    double Weight;
    int Price;
//default Constructor
    public Chocolate()
    {
        System.out.println("Dark Chocolate");
    }
    //parameterized constructor
    public Chocolate(String typeOfChocolate,double Weight,int Price)
    {
    this.typeOfChocolate=typeOfChocolate;
    this.Weight=Weight;
    this.Price=Price;
}
}
public class New {
    public static void main(String[] args) {
        Chocolate Choco=new Chocolate("white Chocolate",2,300);
        System.out.println(Choco.typeOfChocolate +Choco.Weight +Choco.Price);
    }
    
}
