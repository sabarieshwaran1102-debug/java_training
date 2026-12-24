interface Human {
    void speak();
    void walk();
}

public class employee implements Human {

    public void speak() {
        System.out.println("Employee is speaking");
    }

    public void walk() {
        System.out.println("Employee is walking");
    }

    public static void main(String[] args) {
        employee e = new employee();

        e.speak();
        e.walk();
    }
}