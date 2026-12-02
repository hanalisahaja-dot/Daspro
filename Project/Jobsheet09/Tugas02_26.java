import java.util.Scanner;
public class Tugas02_26 {

    static int cariMenu(String[] menu, String nama) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(nama)) {
                return i;
            }
        }
        return -1;
    }

    static void tampilMenu(String[] menu, int[] harga) {
        System.out.println("\n=== DAFTAR MENU ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-16s Rp %,d%n", (i + 1), menu[i], harga[i]);
        }
    }

    public static void main(String[] args) {
        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== KAFE KAMPUS =====");
            System.out.println("1. Lihat daftar menu");
            System.out.println("2. Cari menu");
            System.out.println("3. Buat pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = Integer.parseInt(input.nextLine().trim());

            switch (pilihan) {
                case 1:
                    tampilMenu(menu, harga);
                    break;

                case 2:
                    System.out.print("Masukkan nama menu yang dicari: ");
                    String cari = input.nextLine().trim();
                    int idx = cariMenu(menu, cari);
                    if (idx != -1) {
                        System.out.printf("Menu \"%s\" tersedia, harga Rp %,d%n", menu[idx], harga[idx]);
                    } else {
                        System.out.println("Maaf, menu \"" + cari + "\" tidak tersedia.");
                    }
                    break;

                case 3:
                    tampilMenu(menu, harga);
                    int n;
                    do {
                        System.out.print("\nJumlah item yang ingin dipesan: ");
                        n = Integer.parseInt(input.nextLine().trim());
                        if (n <= 0) {
                            System.out.println("Jumlah harus lebih dari 0!");
                        }
                    } while (n <= 0);

                    String[] pesanan = new String[n];   
                    int[] hargaPesanan = new int[n];
                    int total = 0;

                    for (int i = 0; i < n; i++) {
                        boolean valid = false;
                        while (!valid) {
                            System.out.print("Pesanan ke-" + (i + 1) + ": ");
                            String nama = input.nextLine().trim();
                            int k = cariMenu(menu, nama);
                            if (k == -1) {
                                System.out.println("Menu tidak tersedia, silakan ulangi.");
                            } else {
                                pesanan[i] = menu[k];
                                hargaPesanan[i] = harga[k];
                                total += harga[k];
                                valid = true;
                            }
                        }
                    }

                    System.out.println("\n========== STRUK PESANAN ==========");
                    System.out.printf("%-4s %-18s %12s%n", "No", "Menu", "Harga");
                    System.out.println("-----------------------------------");
                    for (int i = 0; i < n; i++) {
                        System.out.printf("%-4d %-18s Rp %,9d%n", (i + 1), pesanan[i], hargaPesanan[i]);
                    }
                    System.out.println("-----------------------------------");
                    System.out.printf("%-23s Rp %,9d%n", "TOTAL BIAYA", total);
                    System.out.println("===================================");
                    break;

                case 0:
                    System.out.println("Terima kasih, selamat menikmati!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }
}
