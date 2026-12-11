package jobsheet12;

import java.util.Scanner;

public class rekapLoundry22 {

    static Scanner zer = new Scanner(System.in);

    static int[][] inputData(String[] layanan, int jumlahHari) {
        int[][] berat = new int[layanan.length][jumlahHari];
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat " + layanan[i] + " hari ke-" + (j + 1) + " (kg) : ");
                berat[i][j] = zer.nextInt();
            }
            System.out.println();
        }
        return berat;
    }

    static void tampilTabel(String[] layanan, int[] harga, int[][] berat) {
        for (int j = 0; j < berat[0].length; j++) {
            System.out.println("Hari " + (j + 1));
            for (int i = 0; i < berat.length; i++) {
                System.out.println(layanan[i] + ": " + berat[i][j] + " kg");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] berat, int perLayanan) {
        int total = 0;
        for (int j = 0; j < berat[perLayanan].length; j++) {
            total += berat[perLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(String[] layanan, int[][] berat) {
        int terbesar = 0;
        for (int i = 1; i < berat.length; i++) {
            if (totalPerLayanan(berat, i) > totalPerLayanan(berat, terbesar)) {
                terbesar = i;
            }
        }
        System.out.println("Layanan terbanyak: " + layanan[terbesar]
                + " dengan total " + totalPerLayanan(berat, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] berat) {
        int tersibuk = 0;
        int totalSibuk = 0;
        for (int j = 0; j < berat[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < berat.length; i++) {
                totalHari += berat[i][j];
            }
            if (totalHari > totalSibuk) {
                totalSibuk = totalHari;
                tersibuk = j;
            }
        }
        return tersibuk;
    }

    static void tampilPendapatan(String[] layanan, int[] harga, int[][] berat) {
        int totalPendapatan = 0;
        for (int i = 0; i < berat.length; i++) {
            int pendapatan = totalPerLayanan(berat, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan " + berat[0].length + " hari : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = zer.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = zer.nextInt();
        zer.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            layanan[i] = zer.nextLine();
            System.out.print("Harga per kg " + " : ");
            harga[i] = zer.nextInt();
            zer.nextLine();
        }

        System.out.println();
        int[][] berat = inputData(layanan, jumlahHari);

        System.out.println();
        tampilTabel(layanan, harga, berat);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + " : " + totalPerLayanan(berat, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, berat);

        System.out.println();
        int hari = hariTersibuk(berat);
        System.out.println("Hari tersibuk: hari ke-" + (hari + 1));

        System.out.println();
        tampilPendapatan(layanan, harga, berat);
    }
}