import java.util.Locale;
import java.util.Scanner;

public class Tugaspercobaan02_26 {
    static final Locale ID = Locale.forLanguageTag("id-ID");
    static double hitungDiskon(double harga, int tahapKe, int jumlah) {
        if (tahapKe > jumlah) {
            return harga;
        } else {
            double hargaBaru = harga - (0.10 * harga);
            System.out.println("Harga setelah diskon tahap " + tahapKe + ": Rp"
                    + String.format(ID, "%.2f", hargaBaru));
            return hitungDiskon(hargaBaru, tahapKe + 1, jumlah);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlah = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, 1, jumlah);

        System.out.println();
        System.out.println("Harga akhir: Rp" + String.format(ID, "%.2f", hargaAkhir));
    }
}