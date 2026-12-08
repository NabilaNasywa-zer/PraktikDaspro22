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

    public static void main(String[] args) {
        daftarPengunjung(30, "Ali", "Budi", "Citra");
        daftarPengunjung(27,"Andi");
        daftarPengunjung(19, "Doni", "Eti", "Fahmi", "Galih");
        // String[] Tamu = {"Ali", "Budi", "Citra"};
        // daftarPengunjung(Tamu); 
    }
}
