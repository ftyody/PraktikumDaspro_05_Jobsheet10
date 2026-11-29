import java.util.Scanner;
public class SIAKAD_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] nilai = new int[4][3];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Masukkan nilai mahasiswa ke-" + (i + 1) + ":");
            double totalPerSiswa = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah ke-" + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Rata-rata mahasiswa ke-" + (i + 1) + ": " + totalPerSiswa/3);
        }

        System.out.println("\n========================================");
        System.out.println("Daftar nilai mahasiswa:");
        for (int j = 0; j < 3; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < 4; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Rata-rata mata kuliah ke-" + (j + 1) + ": " + totalPerMatkul/4);
        }
        sc.close();
    }
}

