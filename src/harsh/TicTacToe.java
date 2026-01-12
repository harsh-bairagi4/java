package harsh;
import java.util.Scanner;

public class TicTacToe {
    private char[][] board;
    private char currentPlayer;

    public TicTacToe() {
        board = new char[3][3];
        currentPlayer = 'X';
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public void play() {
        System.out.println("Welcome to Tic-Tac-Toe!");

        while (!isGameOver()) {
            printBoard();
            getInput();
            checkWin();
            switchPlayer();
        }

        printResult();
    }

    private void printBoard() {
        System.out.println("  1 2 3");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + 1 + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) {
                    System.out.print('|');
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("  -----");
            }
        }
    }

    private void getInput() {
        Scanner scanner = new Scanner(System.in);
        int row, col;

        do {
            System.out.print("Player " + currentPlayer + ", enter row (1-3) and column (1-3): ");
            row = scanner.nextInt();
            col = scanner.nextInt();
        } while (!isValidMove(row, col));

        board[row - 1][col - 1] = currentPlayer;
    }

    private boolean isValidMove(int row, int col) {
        if (row < 1 || row > 3 || col < 1 || col > 3) {
            System.out.println("Invalid input. Row and column must be between 1 and 3.");
            return false;
        }
        if (board[row - 1][col - 1] != ' ') {
            System.out.println("Cell already occupied. Choose another cell.");
            return false;
        }
        return true;
    }

    private void checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                return;
            }
            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                return;
            }
        }

        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
            printBoard();
            System.out.println("Player " + currentPlayer + " wins!");
            return;
        }
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
            printBoard();
            System.out.println("Player " + currentPlayer + " wins!");
            return;
        }
    }

    private boolean isGameOver() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private void printResult() {
        printBoard();
        System.out.println("It's a draw!");
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}
