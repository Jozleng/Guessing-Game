import java.util.Scanner;
import java.util.Random;

public class GuessGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(10) + 1;
        int count = 0;
        boolean won = false;

        while (count < 5) {
            System.out.print("Guess a random number between 1 and 10: ");
            int guess = input.nextInt();
            count++;
            
            if (guess < secretNumber) {
                System.out.println("Too low!");
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct. You win");
                System.out.println("It took you " + count + " attempts");
                won = true;
                break;
            } 

            int attemptsLeft = 5 - count;
            System.out.println("You have " + attemptsLeft + " attempts left.");
        }

        if (!won) {
            System.out.println("You are out of attempts");
            System.out.println("The correct number was " +  secretNumber);
        }
        
        input.close();
    }
}
