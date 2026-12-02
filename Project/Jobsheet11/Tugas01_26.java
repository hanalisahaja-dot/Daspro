import java.util.Locale;
import java.util.Scanner;
public class Tugas01_26{
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        Scanner sc = new Scanner(System.in);
        Locale id = new Locale("id", "ID"); 
        int[][] jawaban = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                int nilai;
                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    nilai = sc.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("Nilai harus antara 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);
                jawaban[i][j] = nilai;
            }
            System.out.println();
        }

        System.out.println("=== RATA-RATA SETIAP RESPONDEN ===");
        double totalSemua = 0;
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double total = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                total += jawaban[i][j];
            }
            totalSemua += total;
            System.out.printf(id, "Responden %d: %.2f%n", (i + 1), total / JUMLAH_PERTANYAAN);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double total = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                total += jawaban[i][j];
            }
            System.out.printf(id, "Pertanyaan %d: %.2f%n", (j + 1), total / JUMLAH_RESPONDEN);
        }

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        double rataSemua = totalSemua / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.printf(id, "Rata-rata seluruh survei: %.2f%n", rataSemua);

        sc.close();
    }
}