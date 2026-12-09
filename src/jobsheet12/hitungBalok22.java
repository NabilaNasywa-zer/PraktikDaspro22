package jobsheet12;

import java.util.Scanner;

public class hitungBalok22 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int p, l, t, L, vol, lpb;

       for (int i = 0; i < 3; i++) {
        System.out.println("Balok ke-" + (i + 1));
         System.out.println("Masukkan panjang");
         p = input.nextInt();
 
         System.out.println("Masukkan lebar");
         l = input.nextInt();
 
         System.out.println("Masukkan tinggi");
         t = input.nextInt();
 
         L = hitungLuas(p, l);
         System.out.println("Luas persegi panjang adalah " + L);
 
         vol = hitungVolume(t, p, l);
         System.out.println("Volume balok adalah " + vol);

         lpb = hitungLuasPermukaanBalok(p, l, t);
         System.out.println("Luas permukaan balok adalah " + lpb);
         System.out.println();
       }

        input.close();
    }

    static  int hitungLuas (int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume (int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok (int p, int l, int t){
        int Lp = hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t);
        return 2*Lp;
    }
}
