package day8;
public class Stringbuildercon {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Original String: "+ sb);
        sb.append(" World");
        System.out.println("After append: "+sb);
        sb.insert(5, " Java");
        System.out.println("After insert: " +sb);
        sb.delete(5, 10);
        System.out.println("After delete: " + sb);
        sb.replace(0, 5, "Hi");
        System.out.println("After replace: "+ sb);
        System.out.println("Character at index 1: " + sb.charAt(1));
        System.out.println("Length: " + sb.length());
        sb.reverse();
        System.out.println("After reverse: " + sb);            
        String result = sb.toString();
        System.out.println("Converted String: " + result);
    }
}
