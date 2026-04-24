import java.util.Random;
import java.util.Scanner;

class TicTacToe {

    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot (1-9): ");
        return sc.nextInt();
    }

    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        if (board[row][col] != '-') return false;
        return true;
    }

    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void computerMove(char[][] board, char computerSymbol) {
        Random random = new Random();

        while (true) {
            int slot = random.nextInt(9) + 1;
            int[] pos = convertSlotToIndex(slot);
            int row = pos[0];
            int col = pos[1];

            if (isValidMove(board, row, col)) {
                placeMove(board, row, col, computerSymbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        printBoard(board);

        Random random = new Random();
        int toss = random.nextInt(2);

        char playerSymbol;
        char computerSymbol;
        boolean playerTurn;

        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            playerTurn = true;
            System.out.println("Player starts with X");
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            playerTurn = false;
            System.out.println("Computer starts with X");
        }

        if (playerTurn) {
            int slot = getUserInput();
            int[] pos = convertSlotToIndex(slot);

            if (isValidMove(board, pos[0], pos[1])) {
                placeMove(board, pos[0], pos[1], playerSymbol);
            } else {
                System.out.println("Invalid move");
            }
        } else {
            computerMove(board, computerSymbol);
        }

        printBoard(board);
    }
}