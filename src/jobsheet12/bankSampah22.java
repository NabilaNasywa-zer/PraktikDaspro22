package jobsheet12;

import java.util.Scanner;

public class bankSampah22 {

    static Scanner zer = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " : ");
            setoran[i] = zer.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Berat setoran nasabah " + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        double saldo = berat * harga;
        return saldo;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int terbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbanyak]) {
                terbanyak = i;
            }
        }
        return terbanyak;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah: ");
        int n = zer.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println();
        tampilSetoran(setoran);

        System.out.println();
        System.out.println("Total setoran seluruh nasabah : " + totalSetoran(setoran) + " kg");

        System.out.println();
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Saldo nasabah " + (i + 1) + " : Rp" + hitungSaldo(setoran[i], 3000));
        }

        int palingBanyak = nasabahTerbanyak(setoran);
        System.out.println("Setoran terbanyak adalah nasabah " + (palingBanyak + 1) + " dengan berat " + setoran[palingBanyak] + " kg");
    }
}