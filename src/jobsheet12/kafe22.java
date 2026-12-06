package jobsheet12;

import java.util.Scanner;

public class kafe22 {

    public static void Menu(String namaPelanggan, String isMember, int jamKunjung) {
        System.out.println("Selamat datang. " + namaPelanggan + "!");

        if (isMember.equalsIgnoreCase("y")) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp. 15.000");
        System.out.println("2. cappuccino - Rp. 20.000");
        System.out.println("3. Latte - Rp. 22.000");
        System.out.println("4. Teh Tarik - Rp. 12.000");
        System.out.println("5. Roti Bakar - Rp. 10.000");
        System.out.println("6. Mie Goreng - Rp. 18.000");
        System.out.println("===========================");
        System.out.println("Silahkakn pilih menu yang Anda inginkan");
    }

    public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    static double hitungDiskon(int total, String kodePromo, boolean isMember) {
        double diskon;
        if (kodePromo.equals("DISKON50")) {
            diskon = 0.5;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = 0.3;
        } else {
            System.out.println("Kode promo invalid");
            diskon = 0;
        }

        double diskonMem = 0;
        if (isMember) {
            diskonMem = 0.1;
        } else {
            diskonMem = 0;
        }

        double totalBayar = total - ((total * (diskon + diskonMem)));

        return totalBayar;
    }

    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        // Menu("Andi", true, 15);
        int pilihanMenu;

        System.out.print("Masukkan nama pelanggan: ");
        String nama = zer.nextLine();

        System.out.print("Apakah pelanggan adalah member? (y/t): ");
        String isMember = zer.nextLine();

        System.out.print("Masukkan jam kunjung: ");
        int jam = zer.nextInt();

        System.out.println("===============================================");
        Menu(nama, isMember, jam);

        int total = 0;
        while (true) {
            System.out.print("\nMasukkan nomer menu yang ingin anda pesan : ");
            pilihanMenu = zer.nextInt();

            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = zer.nextInt();

            total += hitungTotalHarga22(pilihanMenu, banyakItem);
        }
        System.out.println("===============================================");

        System.out.println("Total harga untuk pesanan Anda: Rp. " + total);

        System.out.println("===============================================");
        
        zer.nextLine();
        System.out.print("Masukkan kode promo : ");
        String kodePromo = zer.nextLine();
        
        double denganDiskon = hitungDiskon(total, kodePromo, isMember.equalsIgnoreCase("y"));
        double besarDiskon = total - denganDiskon;

        System.out.println("Total harga       : Rp. " + total);
        System.out.println("Besar diskon      : Rp. " + besarDiskon);
        System.out.println("Total yang dibayar: Rp. " + denganDiskon);

    }

}
