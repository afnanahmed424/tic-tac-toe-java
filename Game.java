import java.util.Scanner;

public class Game {
    Player p1;
    Player p2;
    Board board = new Board();

    Game(Player p1, Player p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    void start() {
        Scanner sc = new Scanner(System.in);
        Player cur = p1;

        while (true) {
            board.print();
            System.out.print(cur.name + " (" + cur.mark + "), enter position 1-9: ");
            if (!sc.hasNextInt()) {
                if (!sc.hasNext()) {
                    break;
                }
                System.out.println("Please enter a number between 1 and 9.");
                sc.next();
                continue;
            }
            int pos = sc.nextInt();

            if (pos < 1 || pos > 9) {
                System.out.println("Position must be between 1 and 9.");
                continue;
            }

            if (!board.place(pos, cur.mark)) {
                System.out.println("That place is already filled.");
                continue;
            }

            if (board.win(cur.mark)) {
                board.print();
                System.out.println(cur.name + " wins!");
                break;
            }

            if (board.full()) {
                board.print();
                System.out.println("Game draw.");
                break;
            }

            if (cur == p1) {
                cur = p2;
            } else {
                cur = p1;
            }
        }
        sc.close();
    }
}
