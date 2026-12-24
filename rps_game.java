package day10;

import java.util.Scanner;
import java.util.Random;


public class rps_game {
    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== ROCK PAPER SCISSORS ===");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice (1-3): ");
        int user = sc.nextInt();

        int computer = random.nextInt(3) + 1;

        String[] choices = {"Rock", "Paper", "Scissors"};

        if (user < 1 || user > 3) {
            System.out.println("Invalid choice!");
        } else {
            System.out.println("You chose: " + choices[user - 1]);
            System.out.println("Computer chose: " + choices[computer - 1]);

            if (user == computer) {
                System.out.println("It's a Draw!");
            }
            else if ((user == 1 && computer == 3) ||
                     (user == 2 && computer == 1) ||
                     (user == 3 && computer == 2)) {
                System.out.println("You Win!");
            }
            else {
                System.out.println("Computer Wins!");
            }
        }

        sc.close();
    }
}


