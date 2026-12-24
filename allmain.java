package day13a;

abstract class Food{
    String Foodname;
    Food(String Foodname){
        this.Foodname=Foodname;
    }
    abstract void preparefood();
}
class pizza extends Food{
    pizza(){
        super("pizza");
    }
    @Override
    void preparefood(){
        System.out.println("your order "+ Foodname);
        System.out.println("being  prepared");
        System.out.println(Foodname+" ready!");
        System.out.println("--------------");
    }
}

class Burger extends Food{
    Burger(){
        super("Burger");
    }
    @Override
    void preparefood(){
        System.out.println("your order "+ Foodname);
        System.out.println("being  prepared");
        System.out.println(Foodname+" ready!");
    }
}
public class allmain {
    public static void main(String[] args){
        Food a = new pizza();
        Food b = new Burger();
        a.preparefood();
        b.preparefood();
    }
    
}
