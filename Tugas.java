import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survey = new int[10][6];
        int value;
        int total;
        double rata;

        // Flowchart a: menyimpan hasil survei
        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Input value pertanyaan ke-" + (j + 1) + " (1-5): ");
                value = sc.nextInt();

                while (!(value >= 1 && value <= 5)) {
                    System.out.println("Input tidak valid");
                    System.out.print("Input value pertanyaan ke-" + (j + 1) + " (1-5): ");
                    value = sc.nextInt();
                }

                survey[i][j] = value;
            }
        }

        // Flowchart b: rata-rata tiap responden
        System.out.println("\n===== Rata-rata Tiap Responden =====");
        for (int i = 0; i < 10; i++) {
            total = 0;
            for (int j = 0; j < 6; j++) {
                total += survey[i][j];
            }
            rata = (double) total / 6;
            System.out.println("Rata-rata responden ke-" + (i + 1) + ": " + rata);
        }

        // Flowchart c: rata-rata tiap pertanyaan
        System.out.println("\n===== Rata-rata Tiap Pertanyaan =====");
        for (int j = 0; j < 6; j++) {
            total = 0;
            for (int i = 0; i < 10; i++) {
                total += survey[i][j];
            }
            rata = (double) total / 10;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + ": " + rata);
        }

        sc.close();
    }
}