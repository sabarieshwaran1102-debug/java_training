import java.util.Scanner;

public class practice7 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("press p if prremium user or press n if not premium user: ");
        String user = sc.next();
        System.out.print("Enter the amount of purchase: ");
        int amount = sc.nextInt();
        if (amount >= 5000){
            if (user=="p"){
                System.out.print("20% discount" + (amount-(amount*0.2)));
            } else{
                System.out.print("10% discount" + (amount-(amount*0.1)));
            }

        } else if (amount<5000 && amount>=2000){
            System.out.print("5% discount" + (amount-(amount*0.05)));
        } else{
            System.out.print("No discount " + amount);
        }

    }
}
