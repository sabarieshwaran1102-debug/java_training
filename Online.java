package day13a;
abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    abstract void makePayment();
}

class UPIPayment extends Payment {

    UPIPayment() {
        super(678900);
    }

    @Override
    void makePayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful through UPI!");
    }
}

class CreditCard extends Payment {

    CreditCard() {
        super(65000);
    }

    @Override
    void makePayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful through Credit Card!");
    }
}

class Netbanking extends Payment {

    Netbanking() {
        super(150000);
    }

    @Override
    void makePayment() {
        System.out.println("Netbanking Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful through Netbanking!");
    }
}

public class Online {
    public static void main(String[] args) {

        Payment p1 = new UPIPayment();
        Payment p2 = new CreditCard();
        Payment p3 = new Netbanking();

        p1.makePayment();
        System.out.println();
        p2.makePayment();
        System.out.println();
        p3.makePayment();
    }
}
