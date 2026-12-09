import java.util.Scanner;
public class practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your citizenship: ");
        String citizenship = sc.next();
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }
           
            if (citizenship == "indian"){
            System.out.print("You are eligible to vote.");
            } else {
                System.out.print("You are not eligible to vote.");
                }
       

    
    }
}
 