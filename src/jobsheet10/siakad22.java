package jobsheet10;

import java.util.Scanner;

public class siakad22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int mhs = sc.nextInt();

        System.out.print("Masukkan jumlah Mata Kuliah: ");
        int matkul = sc.nextInt();
        int[][] nilai = new int[mhs][matkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            for (int j = 0; j < nilai[i].length; j++) {
                do {
                    System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                    nilai[i][j] = sc.nextInt();
                    if (nilai[i][j] < 1 || nilai[i][j] > 100) {
                        System.out.println("Rentang nilai 0 - 100. Silahkan input ulang!");
                    }
                } while (nilai[i][j] < 1 || nilai[i][j] > 100);
            }
        }
        System.out.println("\n=================================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPermatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPermatkul += nilai[i][j];
            }
            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPermatkul / nilai.length);
        }
    }

}
