import java.util.Scanner;

public class KubusLimas26 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("=== MENU PERHITUNGAN ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi : ");
                    int s1 = input.nextInt();
                    System.out.println("Luas Persegi : " + luasPersegi(s1));
                    break;
                case 2:
                    System.out.print("Masukkan sisi : ");
                    int s2 = input.nextInt();
                    System.out.println("Volume Kubus : " + volumeKubus(s2));
                    break;
                case 3:
                    System.out.print("Masukkan sisi : ");
                    int s3 = input.nextInt();
                    System.out.println("Luas Permukaan Kubus : " + luasPermukaanKubus(s3));
                    break;
                case 4:
                    System.out.print("Masukkan sisi alas : ");
                    int s4 = input.nextInt();
                    System.out.print("Masukkan tinggi limas : ");
                    int t4 = input.nextInt();
                    System.out.printf("Volume Limas Persegi : %.2f%n", volumeLimasPersegi(s4, t4));
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
            System.out.println();
        } while (pilihan != 0);

        input.close();
    }
}