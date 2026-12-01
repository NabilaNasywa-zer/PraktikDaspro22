package jobsheet10;

import java.util.Scanner;

public class tugas1_22 {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);

        int[][] data = new int[10][6];

        for (int i = 0; i < data.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < data[i].length; j++) {
                do {
                    System.out.print("Nilai pertanyaan " + (j + 1) + "(1-5): ");
                    data[i][j] = zer.nextInt();
                    if (data[i][j] < 1 || data[i][j] > 5) {
                        System.out.println("Rentang nilai hanya 1-5. Silahkan masukkan nilai ulang");
                    }
                } while (data[i][j] < 1 || data[i][j] > 5);
            }
        }
        System.out.println("=========================");
        System.out.println("Rata-rata setiap responden");
        for (int i = 0; i < data.length; i++) {
            double rataResp = 0;
            for (int j = 0; j < data[0].length; j++) {
                rataResp += data[i][j];
            }
            System.out.println("\tResponden " + (i + 1) + ": " + rataResp/data[0].length);
        }
        System.out.println("Rata-rata setiap pertanyaan");
        for (int j = 0; j < data[0].length; j++) {
            double rataPertanyaan = 0;
            for (int i = 0; i < data.length; i++) {
                rataPertanyaan += data[i][j];
            }
            System.out.println("\tPertanyaan " + (j + 1) + ": " + rataPertanyaan / data.length);
        }
        int rataSemua = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                rataSemua += data[i][j];
            }
        }
        double rataKeseluruhan = (double) rataSemua / (data.length * data[0].length);
        System.out.println("Rata-rata keseluruhan: " + rataKeseluruhan);
    }
}
