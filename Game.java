import java.util.Random;
import java.util.Scanner;
public class Game {

    public static void createBoard (char [][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = '.';
            }
        }
    }

    public static void printBoard (char [][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        final int BOARD_WIDTH = 30;
        final int BOARD_HEIGHT = 20;

        char [][] gameBoard = new char[BOARD_HEIGHT][BOARD_WIDTH];
        createBoard(gameBoard);

//        Snake:
        int [] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
        int [] snakeY = new int[BOARD_WIDTH * BOARD_HEIGHT];
//        SnakeLength:
        int snakeLength = 1;
//        Starting Position of snake:
        snakeX[0] = BOARD_WIDTH / 2;
        snakeY[0] = BOARD_HEIGHT / 2;
        gameBoard[snakeY[0]][snakeX[0]] = 'S';

//        Food Generation:
        Random random = new Random();
        int foodX = random.nextInt(BOARD_WIDTH);
        int foodY = random.nextInt(BOARD_HEIGHT);

        Scanner sc = new Scanner(System.in);

        char direction = 'R'; // (R : Right, L : Left, U : Up, D : Down)
        int score = 0;
        while (true) {
//            Clear console:
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }

//            Player Inputs:
            System.out.println("Enter (W/A/S/D) to control snake and press enter : ");
            String input = sc.nextLine().toUpperCase();
            if (!input.isEmpty()) {
                char playerInput = input.charAt(0);
                if (playerInput == 'W' && direction != 'D') {
                    direction = 'U';
                } else if (playerInput == 'A' && direction != 'R') {
                    direction = 'L';
                } else if (playerInput == 'D' && direction != 'L') {
                    direction = 'R';
                } else if (playerInput == 'S' && direction != 'U') {
                    direction = 'D';
                }
            }

//            Snake's body movement:
            for (int i = snakeLength - 1; i > 0; i--) {
                snakeX[i] = snakeX[i - 1]; //coordinates of position
                snakeY[i] = snakeY[i - 1];
            }

//            Snake's head movement:
            if (direction == 'R') {
                snakeX[0]++;
            } else if (direction == 'L') {
                snakeX[0]--;
            } else if (direction == 'U') {
                snakeY[0]--;
            } else {
                snakeY[0]++;
            }

//            Collision to wall mechanism:
            if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT) {
                System.out.println("Game Over");
                break;
            }
//            Snake bit itself mechanism:
            boolean isGameOver = false;
            for (int i = 1; i < snakeLength; i++) {
                if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) {
                    System.out.println("Game Over! You bit yourself.");
                    isGameOver = true;
                    break;
                }
            }
            if (isGameOver) {
                score = 0;
                break;
            }

//            Food eating mechanism:
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score++;
                foodX = random.nextInt(BOARD_WIDTH);
                foodY = random.nextInt(BOARD_HEIGHT);
            }


//            Drawing snake's full body:
            createBoard(gameBoard);
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    gameBoard[snakeY[i]][snakeX[i]] = 'S'; //Snake's Head
                } else {
                    gameBoard[snakeY[i]][snakeX[i]] = 'O'; //Snake's Body
                }
            }
            gameBoard[foodY][foodX] = '*';
            printBoard(gameBoard);
            System.out.println("Total Score = " + score);

//            Pause or delay:
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }
}
