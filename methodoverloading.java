package day13a;


public class methodoverloading {
    void calculator(int a, int b) {
        int tot = a+ b;
        System.out.println(tot);
    }

    void calculator(int a, int b, int c) {
        int tot = a+b+c;
        double avg = tot/3.0;
        System.out.println( (avg));

    }
    public static void main(String[] args){
        methodoverloading c = new methodoverloading();
        c.calculator(30, 40);
        c.calculator(30, 40, 50);


    }
}    