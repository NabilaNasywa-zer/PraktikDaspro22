package jobsheet12;

public class pengunjungCafe22 {
    static void daftarPengunjung (int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung nomor meja " + nomorMeja +  ": ");
        // for (int i = 0; i < namaPengunjung.length; i++) {
        //     System.out.println(". " + namaPengunjung[i]);
        // }
        for (String nama : namaPengunjung) {
            System.out.println(". " + nama);
        }
    }
    static int hitungTotalBelanja (int... harga) {
        int totalBelanja = 0;
        for (int i : harga) {
            totalBelanja += i;
        }
        return totalBelanja;
    }

    public static void main(String[] args) {
        daftarPengunjung(30, "Ali", "Budi", "Citra");
        daftarPengunjung(27,"Andi");
        daftarPengunjung(19, "Doni", "Eti", "Fahmi", "Galih");
        // String[] Tamu = {"Ali", "Budi", "Citra"};
        // daftarPengunjung(Tamu); 

        System.out.println("Total 1 argumen : Rp. " + hitungTotalBelanja(13000));
        System.out.println("Total 2 argumen : Rp. " + hitungTotalBelanja(13000, 24000, 12000));
        System.out.println("Total 3 argumen : Rp. " + hitungTotalBelanja(13000, 8000, 36000, 30000, 25000));

    }
}
