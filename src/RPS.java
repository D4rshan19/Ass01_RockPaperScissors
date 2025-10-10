import java.util.Scanner;

public class RPS {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueYN = "";

        do {
            String playerA = "";
            String playerB = "";
            boolean validInput;

            do {
                System.out.println("Enter the move you want for Player A [R], [P]. or [S]");
                playerA = scan.next().trim().toUpperCase();

                validInput = playerA.equals("R") || playerA.equals("P") || playerA.equals("S");

                if (!validInput) {
                    System.out.println("Error, invalid input. Please try again with [R], [P], or [S]");
                }
            } while (validInput);

            do {
                System.out.println("Enter the move you want for Player B [R], [P]. or [S]");
                playerB = scan.next().trim().toUpperCase();

                validInput = playerB.equals("R") || playerB.equals("P") || playerB.equals("S");

                if (!validInput) {
                    System.out.println("Error, invalid input. Please try again with [R], [P], or [S]");
                }
            } while (!validInput);

            if (playerA.equals(playerB)) {
                System.out.println("Its a draw!");
            } else if (
                (playerA.equals("R") && playerB.equals("S")) ||
                        playerA.equals("P") && playerB.equals("R") ||
                        (playerA.equals("S") && playerN.equals("P"))
            ) {
                String winningLine =      getWinningLine(playerA, playerB);
                System.out.println(winningLine);
                System.out.println("Player A is the winner!");
            } else {
                String winningLine = getWinningLine(playerB, playerA);
                System.out.println(winningLine);
                System.out.println("Player B is the winner!");
            }

            do {
                System.out.println("\nDo you want to play again? [Y/N]: ");
                String choice = scan.next().trim().toUpperCase();
                continueYN = !choice.isEmpty() ? choice.charAt() : ' ';

                if (continueYN != 'Y' && continueYN != 'N') {
                    System.out.println("Error, invalid input. Please enter Y or N.");
                }
            } while (continueYN != 'Y' && continueYN != 'N');

        } while (continueYN == 'Y');

        System.out.println("Thank you for playing.");
    }

    private static String getWiningLine(String winningPlay, String loosingPlay) {
        if (winningPlay.equals("R") && loosingPlay.equals("S")) {
            return "Rock beats Scissors";
        } else if (winningPlay.equals("S") && loosingPlay.equals("P")) {
            return "Scissor cuts Paper";
        } else if (winningPlay.equals("P") && loosingPlay.equals("R")) {
            return "Paper beats Rock";
        }
        return "Unknown result";
    }
}
