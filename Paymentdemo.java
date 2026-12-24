package day13;
class Payment{
    void pay(String mode,double amount){
        System.out.println("Paying:"+ amount + "via"+mode);
    }    
}
class upiPayment extends Payment{
    @Override
    void pay(String mode,double amount){
        System.out.println("Zero free UP"+amount+""+mode);
    }
}
public class Paymentdemo{
    public static void main(String[] args){
        Payment p = new upiPayment();
        p.pay("Gpay",3500.0);
    }
}
