package day13;
class Animal{
    void sound(){
        System.out.println("Animal amkes unique sound");
    }
}
class dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
public class overriding {
    public static void main(String[] args){
        Animal d =new Animal();
        dog c = new dog();
        cat f = new cat();
        d.sound();
        c.sound();
        f.sound();

    }
    
}
