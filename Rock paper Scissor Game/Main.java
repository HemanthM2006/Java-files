import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int randomNumber;
        

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        String[] choices = {"rock", "paper", "scissor"};
        String userGuess;
        Boolean gameIsOn = true;
        String yesOrNo;

        

        String rockArt = """
                
                _________________
                |               |
                |               |
                |     ROCK      |
                |               |
                |_______________|

                """;
        String paperArt = """
                
                _________________
                |               |
                |               |
                |     PAPER     |
                |               |
                |_______________|

                """;
        String scissorArt = """
                
                _________________
                |               |
                |               |
                |    SCISSOR    |
                |               |
                |_______________|

                """;

        System.out.println("\n\n");

        System.out.println("***************************************");
        System.out.println("WELCOME TO THE ROCK PAPER SCISSORS GAME");
        System.out.println("***************************************");

        while (gameIsOn) {
            randomNumber = random.nextInt(0, 3);
            String computerChoice = choices[randomNumber];

            /* ----------------------------------------------------------------- */

            System.out.println("\n");

            System.out.print("Enter your choice ( Rock / Paper / Scissor ): ");
            userGuess = scanner.next().toLowerCase();

            if (!userGuess.equals("rock") && !userGuess.equals("paper") && !userGuess.equals("scissor")) {
                System.out.println("❌ Invalid choice! Please enter Rock, Paper, or Scissor.");
                continue; 
            }

            
            System.out.println("You guessed: ");
            switch (userGuess) {
                case "rock" -> System.out.println(rockArt);
                case "paper" -> System.out.println(paperArt);
                case "scissor" -> System.out.println(scissorArt);
            }

            System.out.println("Computer guessed: ");

            switch (computerChoice) {
                case "rock" -> System.out.println(rockArt);
                case "paper" -> System.out.println(paperArt);
                case "scissor" -> System.out.println(scissorArt);
            }

            gameLogic(userGuess, computerChoice);


            System.out.print("Wanna play again? ( Yes / No ): ");
            yesOrNo = scanner.next().toLowerCase();

            if (yesOrNo.equals("no")) {
                System.out.println("Quitting Game...");
                gameIsOn = false;
            }
            
        }


        scanner.close();
    }

    static void gameLogic(String userGuess, String computerChoice) {
        if (userGuess.equals(computerChoice)) {
                System.out.printf("WOW, You both guessed %s, it's a DRAW!!\n", computerChoice);
            } else if (
                (userGuess.equals("rock") && computerChoice.equals("scissor")) ||
                (userGuess.equals("paper") && computerChoice.equals("rock")) ||
                (userGuess.equals("scissor") && computerChoice.equals("paper"))
            ) {
                System.out.println("🎉 You WIN!!");
            } else {
                System.out.println("😢 You LOSE!!");
            }
    }
}