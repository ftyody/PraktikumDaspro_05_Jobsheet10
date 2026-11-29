import java.util.Scanner;

public class BioskopWithScanner_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] penonton = new String[4][2];

        String nama;
        int baris;
        int kolom;
        int menu;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");

            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                System.out.print("Masukkan nama penonton: ");
                nama = sc.nextLine();

                System.out.print("Masukkan nomor baris: ");
                baris = sc.nextInt();
                sc.nextLine();

                System.out.print("Masukkan nomor kolom: ");
                kolom = sc.nextInt();
                sc.nextLine();

                if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                    System.out.println("Nomor baris atau kolom tidak tersedia.");
                } else {
                   
                    if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Peringatan: Kursi baris " + baris + " kolom " + kolom
                                + " sudah terisi oleh penonton lain. Kursi tidak diganti.");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Penonton berhasil dimasukkan.");
                    }
                }

            } else if (menu == 2) {
                // Nomor 5: Kursi kosong ditampilkan sebagai ***
                System.out.println("Daftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("*** ");
                        } else {
                            System.out.print(penonton[i][j] + " ");
                        }
                    }
                    System.out.println();
                }

            } else if (menu == 3) {
                System.out.println("Program selesai.");
                break;

            } else {
                System.out.println("Menu tidak valid.");
            }
        }

        sc.close();
    }
}
