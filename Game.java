
import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();

        String user = "", comp;
        String[] choice = {"rock", "paper", "scissor"};
        String playAgain = "yes";
        boolean again;

        System.out.println("Welcome to the Rock Paper Scissor Game!");
        System.out.println("##############################################");

        do {
            again = true;

            // Validate user input
            while (again) {
                System.out.print("Enter your choice (rock/paper/scissor): ");
                user = s.nextLine().toLowerCase();

                if (!user.equals("rock") && !user.equals("scissor") && !user.equals("paper")) {
                    System.out.println("Invalid choice! Please enter a correct choice.\n");
                } else {
                    again = false;
                }
            }

            // Computer choice
            comp = choice[r.nextInt(3)];

            System.out.println("User choice: " + user);
            System.out.println("Computer choice: " + comp);

            // Result
            if (user.equals(comp)) {
                System.out.println("It's a tie!");
            } else if ((user.equals("rock") && comp.equals("scissor")) ||
                       (user.equals("paper") && comp.equals("rock")) ||
                       (user.equals("scissor") && comp.equals("paper"))) {
                System.out.println("You win!");
            } else {
                System.out.println("You lose!");
            }

            // Ask to play again
            System.out.print("Want to play again? (yes/no): ");
            playAgain = s.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("You have exited the game.");
        s.close();
    }
}
