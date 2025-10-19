import java.util.*;

public class Main {
    static int count = 0;
    static int[] board = new int[9];
    static int[][] winPatterns = {
            { 0, 1, 2 },
            { 0, 3, 6 },
            { 0, 4, 8 },
            { 1, 4, 7 },
            { 2, 5, 8 },
            { 2, 4, 6 },
            { 3, 4, 5 },
            { 6, 7, 8 }
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe!");
        while (true) {
            System.out.println("1. Start Game\n2. How to Play\n3. Exit");
            int choice = sc.nextInt();
            if (choice == 1) {
                count = 0;
                startGame(sc, true);
                board = new int[9];
                System.out.println();
            } else if (choice == 2) {
                System.out.println("How to Play Tic Tac Toe:");
                System.out
                        .println(
                                "- Tic Tac Toe is a two-player game where players take turns marking spaces in a 3x3 grid.");
                System.out.println(
                        "- Player 1 uses 'X' and Player 2 uses 'O'. The first player to get three of their marks in a row (horizontally, vertically, or diagonally) wins.");
                System.out.println("- To make a move, enter the row and column numbers (0-2) of the desired position.");
                System.out.println("Enjoy the game!");
                System.out.println("");
            } else if (choice == 3) {
                System.out.println("Exiting the game. Goodbye!");
                return;
            }
        }

    }

    private static void startGame(Scanner sc, boolean turn) {
        System.out.println("<------------------------- Tic Tac Toe ------------------------->");
        System.out.println("Game Start!");
        printBoard(board);
        // consume leftover newline from previous nextInt() calls (menu selection)
        sc.nextLine();
        for (int i = 0; i < 9; i++) {
            System.out.println("Player " + (turn ? "1" : "2") + "'s turn (" + (turn ? "X" : "O")
                    + "). Enter row (0-2) and column (0-2): ");
            int row, col;
            String line = sc.nextLine();
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 2) {
                System.out.println("Invalid input. Please enter two numbers between 0 and 2.");
                i--;
                continue;
            }
            try {
                row = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers between 0 and 2.");
                i--;
                continue;
            }
            int pos = row * 3 + col;
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position. Try again.");
                i--;
                continue;
            }
            if (board[pos] == 0) {
                board[pos] = turn ? 1 : 2;
                turn = !turn;
            } else {
                System.out.println("Position already taken. Try again.");
                i--;
                continue;
            }
            count++;
            printBoard(board);
            if (count < 5) {
                continue;
            }
            int winner = checkWinner(board);
            if (winner != 0) {
                System.out.println("Player " + winner + " wins!");
                return;
            }
        }
    }

    private static int checkWinner(int[] board) {
        for (int[] pattern : winPatterns) {
            if (board[pattern[0]] != 0 &&
                    board[pattern[0]] == board[pattern[1]] &&
                    board[pattern[1]] == board[pattern[2]]) {
                return board[pattern[0]];
            }
        }
        if (count == 9) {
            System.out.println("It's a draw!");
        }
        return 0;
    }

    static int printBoard(int[] board) {
        System.out.print("    ");
        for (int i = 0; i < 3; i++) {
            System.out.print("  " + i + "  ");
        }
        System.out.println();
        System.out.print("   +");
        for (int i = 0; i < 17; i++) {
            System.out.print("-");
        }
        System.out.println("+");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 3; j++) {
                System.out.print("|  ");
                char mark = board[i * 3 + j] == 1 ? 'X' : board[i * 3 + j] == 2 ? 'O' : '-';
                if (mark == '-') {
                    System.out.print("   ");
                } else {
                    System.out.print(mark + "  ");
                }
                if (j == 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            System.out.print("   +");
            for (int k = 0; k < 17; k++) {
                System.out.print("-");
            }
            System.out.println("+");
        }
        return 0;
    }
}