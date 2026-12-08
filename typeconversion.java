public class typeconversion {
    public static void main(String[] args){
        // Implicit type conversion
        short a = 10;
        double b = a;
        System.out.println(a);
        System.out.println(b);

        // Explicit type conversion 
        float d = 190.7f;
        int c = (int) d;
        System.out.println(d);
        System.out.println(c);
    }
}
