package P15_latihan;

import java.util.Scanner;

public class evaluasiKecepatanInternet22 {
    static double hitungRata (double total, int gagal) {
        double rata = 0;
        int jumlahBerhasil = 5 - gagal;
        if (jumlahBerhasil == 0) {
            rata = 0;
        } else {
            rata = total/jumlahBerhasil;
        }
        return rata;
    }
    static String tentukanStatus (double rata) {
        String status;
        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        double [] hasilUji = new double[5];
        int jumlahGagal = 0;
        double total = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Masukkan hasil uji " + (i + 1) + " : ");
            hasilUji[i] = zer.nextDouble();
            total += hasilUji[i];
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rata = hitungRata(total, jumlahGagal);
        String status = tentukanStatus(rata);

        System.out.println("Jumlah gagal : " + jumlahGagal);
        System.out.println("Rata-rata : " + rata);
        System.out.println("Status : " + status);
    }
}
