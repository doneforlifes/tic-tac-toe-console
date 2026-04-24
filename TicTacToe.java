import java.util.Random;
import java.util.Scanner;

class TicTacToe {

    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        Random random = new Random();
        int toss = random.nextInt(2);

        char playerSymbol;
        char computerSymbol;

        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("Player won the toss and will start first with symbol X");
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer won the toss and will start first with symbol X");
        }

        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);

        int userSlot = getUserInput();
        System.out.println("You selected slot: " + userSlot);
    }
}