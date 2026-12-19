import java.util.Scanner;
public class Percobaan2_26 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }
    static String deretPangkat(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + deretPangkat(x, y - 1);
        }
    }
    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        int hasilRekursif = hitungPangkat(bilangan, pangkat);
        int hasilIteratif = hitungPangkatIteratif(bilangan, pangkat);

        System.out.println("Deret   : " + deretPangkat(bilangan, pangkat) + " = " + hasilRekursif);
        System.out.println("Rekursif: " + hasilRekursif);
        System.out.println("Iteratif: " + hasilIteratif);

        if (hasilRekursif == hasilIteratif) {
            System.out.println("Hasil kedua fungsi SAMA");
        } else {
            System.out.println("Hasil kedua fungsi BERBEDA");
        }
    }
}