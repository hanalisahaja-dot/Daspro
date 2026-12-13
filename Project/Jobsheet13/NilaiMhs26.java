import java.util.Scanner;
public class NilaiMhs26 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static double inputNilai(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("\nNama: ");
            String nama = sc.next();

            double kuis = inputNilai(sc, "Nilai Kuis");
            double uts = inputNilai(sc, "Nilai UTS");
            double uas = inputNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("%s -> Nilai Akhir: %.2f, Status: %s%n", nama, na, status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP KELAS ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
}