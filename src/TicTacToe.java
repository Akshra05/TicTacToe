import java.util.Random;
import java.util.Scanner;

public class TicTacToeGameLoop {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    public static int[] getRowCol(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public static void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                    (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }
        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    public static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void computerMove(char symbol) {
        Random random = new Random();
        int slot;
        int[] pos;

        do {
            slot = random.nextInt(9) + 1;
            pos = getRowCol(slot);
        } while (!isValidMove(pos[0], pos[1]));

        makeMove(pos[0], pos[1], symbol);
        System.out.println("Computer chose slot: " + slot);
    }

    public static int getUserInput(Scanner sc) {
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        boolean gameOver = false;

        while (!gameOver) {
            printBoard();

            if (currentPlayer == 'X') {
                int slot = getUserInput(sc);
                int[] pos = getRowCol(slot);

                if (isValidMove(pos[0], pos[1])) {
                    makeMove(pos[0], pos[1], 'X');
                } else {
                    System.out.println("Invalid move, try again.");
                    continue;
                }
            } else {
                computerMove('O');
            }

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println(currentPlayer + " wins!");
                gameOver = true;
            } else if (isDraw()) {
                printBoard();
                System.out.println("Game is a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }
}