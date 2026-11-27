import java.util.Scanner;

public class Game {
    private Player player1;
    private Player player2;
    private Board board;

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = new Board();
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        Player current = player1;

        while (true) {
            board.printBoard();
            System.out.print(current.getName() + " (" + current.getMark() + "), enter position 1-9: ");
            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Position must be between 1 and 9.");
                continue;
            }

            if (!board.placeMark(position, current.getMark())) {
                System.out.println("That place is already filled.");
                continue;
            }

            if (board.checkWinner(current.getMark())) {
                board.printBoard();
                System.out.println(current.getName() + " wins!");
                break;
            }

            if (board.isFull()) {
                board.printBoard();
                System.out.println("Game draw.");
                break;
            }

            if (current == player1) {
                current = player2;
            } else {
                current = player1;
            }
        }
        sc.close();
    }
}
