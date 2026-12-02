import java.util.Scanner;
public class Siakad26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();
        System.out.print("Jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.printf("Nilai rata-rata: %.2f%n", totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");
        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMataKuliah = 0;
            for (int i = 0; i < nilai.length; i++) {
                totalPerMataKuliah += nilai[i][j];
            }
            System.out.printf("Mata kuliah %d: %.2f%n", (j + 1), totalPerMataKuliah / nilai.length);
        }

        sc.close();
    }
}