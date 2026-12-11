package P15_latihan;

import java.util.Scanner;

public class rekapJamKerja22 {
    static int cariJamTerbanyak(int[] jam) {
        int banyak = jam[0];
        for (int k = 1; k < jam.length; k++) {
            if (jam[k] > banyak) {
                banyak = jam[k];
            }
        }
        return banyak;
    }

    static String tentukanStatusLembur(int total) {
        String status;
        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        int n = zer.nextInt();

        int[][] jamKerja = new int[n][5];
        String[] nama = new String[n];
        int[] totalHari = new int[5];
        int total;

        for (int i = 0; i < n; i++) {
            System.out.print("Input nama : ");
            zer.nextLine();
            nama[i] = zer.nextLine();

            total = 0;
            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Masukkan jumlah jam kerja hari ke-" + (j + 1) + " : ");
                    jamKerja[i][j] = zer.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);

                total += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);

            System.out.println("==================================");
            System.out.println("Nama          : " + nama[i]);
            System.out.println("Total jam     : " + total);
            System.out.println("Jam terbanyak : " + jamTerbanyak);
            System.out.println("Status        : " + status);
            System.out.println();
        }

        int hariTerbanyak = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Total hari ke-" + (j + 1) + " : " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTerbanyak]) {
                hariTerbanyak = j;
            }
        }
        System.out.println("Hari tertinggi adalah hari ke-" + (hariTerbanyak + 1));
    }
}