package jobsheet10;

import java.util.Scanner;

public class bioskopWithScanner22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan = "";
        String[][] penonton = new String[4][2];
        int menu;
        boolean terisi;

        do {
            System.out.println("Menu");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();
                
            switch (menu) {
                case 1:
                    do {
                      do {
                          System.out.print("Masukkan nama: ");
                          nama = sc.nextLine();
                          do {
                            System.out.print("Masukkan baris (1-4): ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom (1-2): ");
                            kolom = sc.nextInt();
                            sc.nextLine();
                            terisi = false;

                            if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi telah terisi. Silahkan pilih kursi lain");
                            }else {      
                              penonton[baris - 1][kolom - 1] = nama;
                              terisi = true;
                            }
                          } while (!terisi);
                          
                        if(baris < 1 || kolom > penonton[0].length || kolom < 1 || baris > penonton.length) {
                              System.out.println("Baris / kolom tidak valid. Input ulang");
                        } 
                      } while (baris < 1 || kolom > penonton[0].length || kolom < 1 || baris > penonton.length);


                        System.out.print("Input penonton lainnya? (y/n) : ");
                        pilihan = sc.nextLine();
                        System.out.println("=================================");
                    } while (pilihan.equalsIgnoreCase("y"));
                    break;
                        
                case 2:
                    System.out.println("Daftar penonton");
                    for (int i = 0; i < penonton.length; i++) {
                         if (penonton[i] == null) continue;
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) penonton[i][j] = "***";
                        }
                        System.out.println("Penonton baris kursi ke-" + (i + 1) + ": "+ String.join(", ", penonton[i]));
                    }
                    break;
                    
                case 3:
                    break;
                            
                default:
                    System.out.println("Pilihan menu tidak valid");
                    break;
            }
            System.out.println("=================================");
            
        } while (menu != 3);
    }
}