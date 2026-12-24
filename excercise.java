package day12;

class fruit{
    String name = "Orange";
    
}
class juice extends fruit{
    String name = "watermelon juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class excercise{
    public static void main(String[] args){
          juice c = new juice();
          c.display();
    }
}    