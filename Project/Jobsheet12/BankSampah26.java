import java.util.Scanner;

public class BankSampah26 {
    static final double HARGA_PER_KG = 3000;

    static double[] inputSetoran(int n, Scanner input) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg) : ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah (N) : ");
        int n = input.nextInt();

        double[] setoran = inputSetoran(n, input);

        System.out.println("\n=== DATA SETORAN ===");
        tampilSetoran(setoran);

        System.out.println("\n=== SALDO TIAP NASABAH (Rp" + (int) HARGA_PER_KG + "/kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d : Rp%,.0f%n", i + 1, saldo);
        }

        double total = totalSetoran(setoran);
        System.out.printf("%nTotal setoran seluruh nasabah : %.2f kg%n", total);

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("Setoran terbanyak : nasabah ke-%d (%.2f kg)%n", idx + 1, setoran[idx]);

        input.close();
    }
}