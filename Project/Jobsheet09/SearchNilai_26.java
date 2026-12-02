import java.util.Scanner;

public class SearchNilai_26 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyaknya elemen array: ");
        int n = input.nextInt();

        int[] nilai = new int[n];

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai ke-" + i + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.print("Masukkan nilai yang dicari (key): ");
        int key = input.nextInt();

        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai yang dicari tidak ditemukan.");
            System.out.println("Detail pencarian:");
            System.out.println("- Nilai yang dicari : " + key);
            System.out.println("- Jumlah elemen     : " + nilai.length);
            System.out.print("- Isi array         : [");
            for (int i = 0; i < nilai.length; i++) {
                System.out.print(nilai[i]);
                if (i < nilai.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            System.out.println("Nilai " + key + " tidak terdapat pada seluruh " + nilai.length + " elemen array.");
        }

        input.close();
    }
}
