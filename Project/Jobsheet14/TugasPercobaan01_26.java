import java.util.Scanner;

public class TugasPercobaan01_26 {
    static int suku(int k, boolean ganjil) {
        if (ganjil) {
            return 2 * k - 1;
        } else {
            return 2 * k;
        }
    }
    static int jumlahRekursif(int n, boolean ganjil) {
        if (n == 0) {
            return 0;
        } else {
            return suku(n, ganjil) + jumlahRekursif(n - 1, ganjil);
        }
    }
    static String deretRekursif(int n, boolean ganjil) {
        if (n == 1) {
            return String.valueOf(suku(1, ganjil));
        } else {
            return deretRekursif(n - 1, ganjil) + " + " + suku(n, ganjil);
        }
    }
    static int jumlahIteratif(int n, boolean ganjil) {
        int total = 0;
        for (int k = 1; k <= n; k++) {
            total = total + suku(k, ganjil);
        }
        return total;
    }
    static String deretIteratif(int n, boolean ganjil) {
        String deret = "";
        for (int k = 1; k <= n; k++) {
            if (k > 1) {
                deret = deret + " + ";
            }
            deret = deret + suku(k, ganjil);
        }
        return deret;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nomor absen: ");
        int absen = sc.nextInt();
        boolean ganjil = (absen % 2 != 0);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("N harus lebih besar dari 0");
            return;
        }
        if (ganjil) {
            System.out.println("\n[Absen ganjil] Penjumlahan " + n + " bilangan ganjil pertama");
        } else {
            System.out.println("\n[Absen genap] Penjumlahan " + n + " bilangan genap pertama");
        }
        int hasilRekursif = jumlahRekursif(n, ganjil);
        int hasilIteratif = jumlahIteratif(n, ganjil);

        System.out.println("\nRekursif:");
        System.out.println(deretRekursif(n, ganjil) + " = " + hasilRekursif);

        System.out.println("\nIteratif:");
        System.out.println(deretIteratif(n, ganjil) + " = " + hasilIteratif);

        System.out.println();
        if (hasilRekursif == hasilIteratif) {
            System.out.println("Hasil kedua fungsi SAMA");
        } else {
            System.out.println("Hasil kedua fungsi BERBEDA");
        }
    }
}
