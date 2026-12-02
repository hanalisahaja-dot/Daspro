import java.util.Scanner;
public class RekapLaundry26 {
    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static int[][] inputData(Scanner input) {
        int[][] data = new int[namaLayanan.length][namaHari.length];
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("Layanan: " + namaLayanan[i]);
            for (int j = 0; j < namaHari.length; j++) {
                System.out.print("  Berat cucian hari " + namaHari[j] + " (kg) : ");
                data[i][j] = input.nextInt();
            }
        }
        return data;
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-8s", hari);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", namaLayanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + namaLayanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data) {
        long totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-14s: Rp%,d%n", namaLayanan[i], pendapatan);
        }
        System.out.printf("Total pendapatan 6 hari: Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] data = inputData(input);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(data);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(data);

        int h = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[h]);

        System.out.println("\n=== PENDAPATAN ===");
        tampilPendapatan(data);

        input.close();
    }
}
