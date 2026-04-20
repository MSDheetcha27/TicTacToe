public class uc1_tictactoe {
    public static void main(String[] args) {
        // Step 1: Create a 2D array to represent the board
        char[][] board = new char[3][3];

        // Step 2: Initialize all cells with '-'
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }

        // Step 3: Print the board in a readable format
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println(); // Move to next line after each row
        }
    }
}
