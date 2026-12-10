package jobsheet12;

import java.util.Scanner;

public class kubusLimas22 {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        int L, vol, Lk;
        double volLimP;
        int pilih;
        int t, s;

        do {
            System.out.println("===== HITUNG BANGUN RUANG =====");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Exit");

            System.out.print("Masukkan pilihan : ");
            pilih = zer.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan jumlah sisi : ");
                    s = zer.nextInt();
                    L = luasPersegi(s);
                    System.out.println("Luas persegi adalah " + L);
                    break;

                case 2:
                    System.out.print("Masukkan jumlah sisi : ");
                    s = zer.nextInt();
                    vol = volumePersegi(s);
                    System.out.println("Volume persegi adalah " + vol);
                    break;

                case 3:
                    System.out.print("Masukkan jumlah sisi : ");
                    s = zer.nextInt();
                    Lk = luasPermukaanKubus(s);
                    System.out.println("Luas permukaan kubus adalah " + Lk);
                    break;

                case 4:
                    System.out.print("Masukkan jumlah sisi : ");
                    s = zer.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    t = zer.nextInt();

                    System.out.println();
                    volLimP = volLimasPersegi(s, t);
                    System.out.println("Luas permukaan kubus adalah " + volLimP);

                    break;

                case 0:
                    System.out.println("Selesai");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
            System.out.println();

        } while (pilih != 0);

    }

    static int luasPersegi(int s) {
        int hitungLuas = s * s;
        return hitungLuas;
    }

    static int volumePersegi(int s) {
        int hitungVolume = s * s * s;
        return hitungVolume;
    }

    static int luasPermukaanKubus(int s) {
        int hitungLPermukaan = 6 * s ^ 2;
        return hitungLPermukaan;
    }

    static double volLimasPersegi(int s, int t) {
        double hitVolLimPersegi = (double) s * t / 3;
        return hitVolLimPersegi;
    }
}
