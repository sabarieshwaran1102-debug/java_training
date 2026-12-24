package Day11;
public class method {
    String name="Yasin";
    void display(){
        System.out.println(name);
    }
    void show(method s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }

    public static void main(String[] args) {
        method m = new method();
        m.callDisplay();
    }
}
