import java.util.Scanner;
public class BioskopWithScanner_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        String nama;
        int baris;
        int kolom;
        String next;

        while (true) {
            System.out.print("Masukkan nama penonton : ");
            nama = sc.nextLine();
            System.out.print("Masukkan nama baris : ");
            baris = sc.nextInt();
            System.out.print("Masukkan nama kolom : ");
            kolom = sc.nextInt();
            sc.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya ? (y/n): ");
            next = sc.nextLine();
            if (!next.equals("y")) {
                break;
            }
        }
    }
}
