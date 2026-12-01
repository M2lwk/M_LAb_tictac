import java.util.Scanner;

public class Main {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean playAgain;



        do {
            clearBoard();
            String player = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();
                int rowMove;
                int colMove;

                do {
                    rowMove = getRangedInt(in, "Player " + player + ", enter your row move", 1, ROWS) - 1;
                    colMove = getRangedInt(in, "Player " + player + ", enter your column move", 1, COLS) - 1;

                    if (!isValidMove(rowMove, colMove)) {
                        System.out.println("Invalid move! That space is already taken. Try again.");
                    }
                } while (!isValidMove(rowMove, colMove));

                board[rowMove][colMove] = player;
                moveCount++;

                if (moveCount >= 5 && isWin(player)) {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                } else if (moveCount >= 7 && isTie()) {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                } else {
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = getYNConfirm(in, "Would you like to play again?");
        } while (playAgain);

        System.out.println("Thanks for playing!");
        in.close();
    }

    private static void clearBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\n-------------");
        for (int row = 0; row < ROWS; row++) {
            System.out.print("| ");
            for (int col = 0; col < COLS; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isColWin(player) || isRowWin(player) || isDiagnalWin(player);
    }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COLS; col++) {
            boolean colWin = true;
            for (int row = 0; row < ROWS; row++) {
                if (!board[row][col].equals(player)) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROWS; row++) {
            boolean rowWin = true;
            for (int col = 0; col < COLS; col++) {
                if (!board[row][col].equals(player)) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        boolean mainDiagWin = true;
        boolean antiDiagWin = true;

        for (int i = 0; i < ROWS; i++) {
            if (!board[i][i].equals(player)) {
                mainDiagWin = false;
            }
            if (!board[i][COLS - 1 - i].equals(player)) {
                antiDiagWin = false;
            }
        }
        return mainDiagWin || antiDiagWin;
    }

    private static boolean isTie() {
        boolean hasEmptySpace = false;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (board[row][col].equals(" ")) {
                    hasEmptySpace = true;
                    break;
                }
            }
        }
        if (!hasEmptySpace) {
            return true;
        }

        for (int row = 0; row < ROWS; row++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int col = 0; col < COLS; col++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }

        for (int col = 0; col < COLS; col++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int row = 0; row < ROWS; row++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }

        boolean mainHasX = false;
        boolean mainHasO = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][i].equals("X")) mainHasX = true;
            if (board[i][i].equals("O")) mainHasO = true;
        }
        if (!(mainHasX && mainHasO)) return false;

        boolean antiHasX = false;
        boolean antiHasO = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][COLS - 1 - i].equals("X")) antiHasX = true;
            if (board[i][COLS - 1 - i].equals("O")) antiHasO = true;
        }
        if (!(antiHasX && antiHasO)) return false;

        return true;
    }

    private static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean done = false;
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();
                if (retVal >= low && retVal <= high) {
                    done = true;
                } else {
                    System.out.println("Number is out of range [" + low + " - " + high + "].");
                }
            } else {
                String trash = pipe.nextLine();
                System.out.println("Invalid input (" + trash + "). Please enter a valid integer.");
            }
        } while (!done);
        return retVal;
    }

    private static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response;
        while (true) {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y")) {
                return true;
            } else if (response.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        }
    }
}
