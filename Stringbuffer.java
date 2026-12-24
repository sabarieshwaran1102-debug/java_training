package day8;

public class Stringbuffer {
    public static void main(String[] args){
        StringBuffer str = new StringBuffer("Hello");
        str.append(" World");
        System.out.println(str);
        str.insert(2,"oo");
        System.out.println(str);
        str.delete(2,4);
        System.out.println(str);
        str.insert(2,"bros");
        System.out.println(str);
        str.replace(7,10,"logo ");
        System.out.println(str);
        str.reverse(); 
        System.out.println(str);
        System.out.println(str.charAt(7));
       
        System.out.println(str.length());
        System.out.println(str.capacity ());
        

    }
}
