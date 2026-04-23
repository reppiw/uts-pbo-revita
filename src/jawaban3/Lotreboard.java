package jawaban3;

import java.util.Random;

public class Lotreboard {
    char[][] board = new char[4][5];
    boolean[][] revealed = new boolean[4][5];
    int[][] data = new int[4][5];

    public void generateBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                data[i][j] = 0;
                revealed[i][j] = false;
                board[i][j] = '*';
            }
        }

        Random rand = new Random();
        int bom = 0;

        while (bom < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);

            if (data[r][c] == 0) {
                data[r][c] = 1;
                bom++;
            }
        }
    }

    public void displayBoard() {
        System.out.println("\n-----------");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!revealed[i][j]) {
                    System.out.print("* ");
                } else {
                    if (data[i][j] == 1) {
                        System.out.print("X ");
                    } else {
                        System.out.print("O ");
                    }
                }
            }
            System.out.println();
        }
    }

    public boolean bukaKotak(int r, int c) {
        if (revealed[r][c]) {
            System.out.println("Kotak sudah dibuka!");
            return true;
        }

        revealed[r][c] = true;

        if (data[r][c] == 1) {
            board[r][c] = 'X';
            return false;
        } else {
            board[r][c] = 'O';
            return true;
        }
    }

    public boolean semuaAmanTerbuka() {
        int count = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (revealed[i][j] && data[i][j] == 0) {
                    count++;
                }
            }
        }

        return count == 18;
    }

    public void tampilkanSemua() {
        System.out.println("\n-------- HASIL AKHIR --------");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (data[i][j] == 1) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }
}