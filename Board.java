public class Board {
    char[][] grid = new char[3][3];

    Board() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    void print() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + grid[i][0] + " | " + grid[i][1] + " | " + grid[i][2]);
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    boolean place(int pos, char m) {
        int r = (pos - 1) / 3;
        int c = (pos - 1) % 3;
        if (grid[r][c] != ' ') {
            return false;
        }
        grid[r][c] = m;
        return true;
    }

    boolean full() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    boolean win(char m) {
        for (int i = 0; i < 3; i++) {
            if (grid[i][0] == m && grid[i][1] == m && grid[i][2] == m) {
                return true;
            }
            if (grid[0][i] == m && grid[1][i] == m && grid[2][i] == m) {
                return true;
            }
        }
        if (grid[0][0] == m && grid[1][1] == m && grid[2][2] == m) {
            return true;
        }
        if (grid[0][2] == m && grid[1][1] == m && grid[2][0] == m) {
            return true;
        }
        return false;
    }
}
