package day12;

class Calculator{
    int  add(int a , int b){
        return a+b;
    }
    int mul(int a , int b, int c){
        return a*b*c;
    }
    double div(double a ,double b){
        return a/b;
    }
    double add(int a ,double b){
        return a+ b;
    }
}
public class Calculator1{
    public static void main(String[] args){
        Calculator c = new Calculator();
        System.out.println(c.add(12,12));
        System.out.println(c.mul(12,14,56));
        System.out.println(c.div    (24.3,23));
        System.out.println(c.add(12,24.5));
    }
}