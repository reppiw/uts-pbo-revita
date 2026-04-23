package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lotreboard game = new Lotreboard();

        game.generateBoard();

        boolean jalan = true;

        System.out.println("\n-------- LOTRE GOSOK --------");

        while (jalan) {
            game.displayBoard();

            System.out.print("\nMasukkan baris (0-3): ");
            int r = input.nextInt();

            System.out.print("Masukkan kolom (0-4): ");
            int c = input.nextInt();

            if (r < 0 || r > 3 || c < 0 || c > 4) {
                System.out.println("Input tidak valid!");
                continue;
            }

            boolean aman = game.bukaKotak(r, c);

            if (!aman) {
                System.out.println("\nKamu kena bom!");
                game.tampilkanSemua();
                break;
            }

            if (game.semuaAmanTerbuka()) {
                System.out.println("\nKamu menang!");
                game.tampilkanSemua();
                break;
            }
        }

        input.close();
    }
}
