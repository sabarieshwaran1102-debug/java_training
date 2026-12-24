package Day11;
public class Student {
    String name;
    int age;
    Student(String n, int m) {
        name = n;
        age = m;
    }
    void display() {
        System.out.println(name);
        System.out.println(age);
    }


    public static void main(String[] args) {
        Student s1 = new Student("Yasin",20);
        Student s2 = new Student("Yakesh",90);
        s1.display();
        s2.display();
    }
}
