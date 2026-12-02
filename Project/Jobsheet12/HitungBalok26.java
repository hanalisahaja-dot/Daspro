import java.util.Scanner;

public class HitungBalok26 {
    static int hitungLuas(int p, int l) {
        return p * l;
    }

    static int hitungVolume(int p, int l, int t) {
        return hitungLuas(p, l) * t;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i);
            System.out.print("Masukkan Panjang : ");
            int p = input.nextInt();
            System.out.print("Masukkan Lebar : ");
            int l = input.nextInt();
            System.out.print("Masukkan Tinggi : ");
            int t = input.nextInt();

            System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume: " + hitungVolume(p, l, t));
            System.out.println();
        }

        input.close();
    }
}