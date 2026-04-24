import java.util.Random;
import java.util.Scanner;

class TicTacToe {

    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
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

        int slot = getUserInput();

        int[] position = convertSlotToIndex(slot);
        int row = position[0];
        int col = position[1];

        if (isValidMove(board, row, col)) {
            System.out.println("Valid move");
        } else {
            System.out.println("Invalid move");
        }
    }
}