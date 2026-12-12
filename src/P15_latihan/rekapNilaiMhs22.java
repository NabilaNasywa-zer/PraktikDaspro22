package P15_latihan;

import java.util.Scanner;

public class rekapNilaiMhs22 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double nA = 0.35 * kuis + 0.15 * uts + 0.3 * uas + 0.2 * rataTugas;
        return nA;
    }

    static String tentukanStatus(double nA) {
        String status;
        if (nA > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        int jmlMhs = 0, jmlLulus = 0, jmTidakLulus = 0;
        String nama, tambah;
        double kuis = 0, uts = 0, uas = 0, rataTugas = 0;

        do {
            System.out.print("Masukkan nama : ");
            nama = zer.nextLine();

            System.out.print("Masukkan nilai kuis : ");
            kuis = zer.nextDouble();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid! silahkan input ulang!");
                System.out.print("Masukkan nilai kuis : ");
                kuis = zer.nextDouble();
            }

            System.out.print("Masukkan nilai UTS : ");
            uts = zer.nextDouble();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid! silahkan input ulang!");
                System.out.print("Masukkan nilai UTS : ");
                uts = zer.nextDouble();
            }

            System.out.print("Masukkan nilai UAS : ");
            uas = zer.nextDouble();
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid! silahkan input ulang!");
                System.out.print("Masukkan nilai UAS : ");
                uas = zer.nextDouble();
            }

            double totalTugas = 0, tugas = 0;
            for (int i = 0; i <= 4; i++) {
                System.out.print("Masukkan nilai tugas " + (i + 1) + " : ");
                tugas = zer.nextDouble();
                while (tugas < 0 || tugas > 100) {
                    System.out.println("Nilai tidak valid! silahkan input ulang!");
                    System.out.print("Masukkan nilai tugas " + (i + 1) + " : ");
                    tugas = zer.nextDouble();
                }
                totalTugas += tugas;
            }
            rataTugas = totalTugas / 5;

            double nA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nA);

            System.out.println("================================================");
            System.out.println("Nama                  : " + nama);
            System.out.println("Nilai akhir mahasiswa : " + nA);
            System.out.println("Status                : " + status);
            System.out.println();

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t) : ");
            tambah = zer.next();
            zer.nextLine();

            System.out.println("================================================");

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println();
        System.out.println("Jumlah mahasiswa   : " + jmlMhs);
        System.out.println("Jumlah lulus       : " + jmlLulus);
        System.out.println("Jumlah tidak lulus : " + jmTidakLulus);
    }
}