package Day11;
public class Student1 {
    String name;
    int age;
    Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        System.out.println("Main method started");
        Student1 s1 = new Student1("Yasin",20);
        s1.display();
    }    
}