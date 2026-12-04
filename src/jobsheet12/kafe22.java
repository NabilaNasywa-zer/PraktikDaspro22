package jobsheet12;

public class kafe22 {
    public static void Menu() {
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

    public static void main(String[] args) {
        Menu();
        int kursi = jumlahKursi();
        System.out.println("Jumlah kursi kafe yang tersedia " + kursi);
    }

    static int jumlahKursi (){
        return 24;
    }
    
}
