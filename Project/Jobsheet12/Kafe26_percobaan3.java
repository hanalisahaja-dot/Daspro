import java.util.Scanner;

public class Kafe26_percobaan3 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
        System.out.println("(Masukkan 0 untuk selesai memesan)");
    }

    public static boolean menuValid(int pilihanMenu) {
        return pilihanMenu >= 1 && pilihanMenu <= 6;
    }

    public static int hitungTotalHarga26(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static int hitungDiskonPromo(String kodePromo) {
        if (kodePromo.equals("DISKON50")) {
            return 50;
        } else if (kodePromo.equals("DISKON30")) {
            return 30;
        } else {
            return 0;
        }
    }

    public static int hitungPotongan(int harga, int persen) {
        return harga * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String namaPelanggan = "Andi";
        boolean isMember = true;

        Menu(namaPelanggan, isMember);

        int totalHarga = 0;

        while (true) {
            System.out.print("\nMasukkan nomor menu (0 = selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (!menuValid(pilihanMenu)) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();

            if (banyakItem <= 0) {
                System.out.println("Jumlah harus lebih dari 0");
                continue;
            }

            int subtotal = hitungTotalHarga26(pilihanMenu, banyakItem);
            totalHarga += subtotal;
            System.out.println("Subtotal menu ini: Rp" + subtotal);
        }

        int persenMember = isMember ? 10 : 0;
        int potonganMember = hitungPotongan(totalHarga, persenMember);
        int setelahMember = totalHarga - potonganMember;

        System.out.print("\nMasukkan kode promo: ");
        String kodePromo = sc.next();

        int persenPromo = hitungDiskonPromo(kodePromo);
        if (persenPromo == 0) {
            System.out.println("Kode promo invalid");
        }
        int potonganPromo = hitungPotongan(setelahMember, persenPromo);

        int totalDiskon = potonganMember + potonganPromo;
        int totalBayar = totalHarga - totalDiskon;

        System.out.println("\n========== RINGKASAN ==========");
        System.out.println("Total harga       : Rp" + totalHarga);
        System.out.println("Besar diskon      : Rp" + totalDiskon);
        System.out.println("Total yang dibayar: Rp" + totalBayar);
        System.out.println("===============================");
    }
}