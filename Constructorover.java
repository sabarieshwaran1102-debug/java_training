package Day11;
public class Constructorover {
    String name;
    int age;
    String department;
    Constructorover(){
        name="Unknown";
        age=0;
        department="Null";
    }
    Constructorover(String n){
        name = n;
        age=18;
        department="AIDS";
    }
    Constructorover(String n,int a){
        name =n;
        age=a;
        department="AIDS";
    }
    Constructorover(String  n,int a,String c){
        name = n;
        age =a;
        department=c;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
    public static void main(String[] args) {
        Constructorover c1 = new Constructorover();
        Constructorover c2 = new Constructorover("Yakesh");
        Constructorover c3 = new Constructorover("Yasin",18);
        Constructorover c4 = new Constructorover("Pratheebha",300,"CS");
        c1.display();
        c2.display();
        c3.display();
        c4.display();
    }
}








