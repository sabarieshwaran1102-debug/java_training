package Day11;

public class Calculator {
    
    void add(){
        int a=10;
        int b=20;
        System.out.println(a+b);
    }
    void display(){
        System.out.println("Calling add method");
        this.add();
    }

   
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.display();
    }
}