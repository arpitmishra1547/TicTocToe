import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // initialize board
        for(int row = 0; row < 3; row++){
            for(int col = 0; col < 3; col++){
                board[row][col] = ' ';
            }
        }

        char player = 'X';
        boolean gameOver = false;
        Scanner scanner = new Scanner(System.in);

        while(!gameOver){

            printBoard(board);

            System.out.println("Player " + player + " enter row and column (0-2): ");

            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // input validation
            if(row < 0 || row > 2 || col < 0 || col > 2){
                System.out.println("Invalid position! Try again.");
                continue;
            }

            // check empty cell
            if(board[row][col] == ' '){

                board[row][col] = player;

                if(haveWon(board, player)){
                    printBoard(board);
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                }
                else if(isBoardFull(board)){
                    printBoard(board);
                    System.out.println("It's a draw!");
                    gameOver = true;
                }
                else{
                    // switch player
                    player = (player == 'X') ? 'O' : 'X';
                }

            } else{
                System.out.println("Cell already occupied! Try again.");
            }
        }

        scanner.close();
    }


    // print board
    public static void printBoard(char[][] board){

        for(int row = 0; row < 3; row++){

            for(int col = 0; col < 3; col++){

                System.out.print(board[row][col]);

                if(col < 2){
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if(row < 2){
                System.out.println("---------");
            }
        }
    }


    // check winner
    public static boolean haveWon(char[][] board, char player){

        // rows
        for(int row = 0; row < 3; row++){
            if(board[row][0] == player &&
                    board[row][1] == player &&
                    board[row][2] == player){
                return true;
            }
        }

        // columns
        for(int col = 0; col < 3; col++){
            if(board[0][col] == player &&
                    board[1][col] == player &&
                    board[2][col] == player){
                return true;
            }
        }

        // diagonal
        if(board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player){
            return true;
        }

        if(board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player){
            return true;
        }

        return false;
    }


    // check draw
    public static boolean isBoardFull(char[][] board){

        for(int row = 0; row < 3; row++){
            for(int col = 0; col < 3; col++){
                if(board[row][col] == ' '){
                    return false;
                }
            }
        }

        return true;
    }
}