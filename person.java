interface Human {
    void speak();
    void walk();
}

public class person implements Human {

    public void speak() {
        System.out.println("Person is speaking");
    }

    public void walk() {
        System.out.println("Person is walking");
    }

    public static void main(String[] args) {
        person p = new person();

        p.speak();
        p.walk();
    }
}