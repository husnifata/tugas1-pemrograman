import java.util.Scanner;

public class Main {
    static Menu[] daftarMenu = {
        new Menu("Nasi Padang", 25000, "Makanan"),
        new Menu("Ayam Bakar", 20000, "Makanan"),
        new Menu("Sate Ayam", 15000, "Makanan"),
        new Menu("Mie Goreng", 12000, "Makanan"),
        new Menu("Es Teh", 5000, "Minuman"),
        new Menu("Es Jeruk", 7000, "Minuman"),
        new Menu("Jus Alpukat", 15000, "Minuman"),
        new Menu("Kopi Hitam", 10000, "Minuman")
    };

    public static void main(String[] args) {
        tampilkanDaftarMenu();
        prosesPesanan();
    }

    public static void tampilkanDaftarMenu() {
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        System.out.println("--- Kategori Makanan ---");
        System.out.println("1. " + daftarMenu[0].nama + " - Rp" + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " - Rp" + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " - Rp" + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " - Rp" + daftarMenu[3].harga);
        
        System.out.println("\n--- Kategori Minuman ---");
        System.out.println("5. " + daftarMenu[4].nama + " - Rp" + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " - Rp" + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " - Rp" + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " - Rp" + daftarMenu[7].harga);
        System.out.println("============================\n");
    }

    public static void prosesPesanan() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Input Pesanan (Maksimal 4 Menu)");
        
        // Pesanan 1
        System.out.print("Pesanan 1 (Nama Menu): ");
        String nama1 = sc.nextLine();
        System.out.print("Jumlah: ");
        int qty1 = sc.nextInt(); sc.nextLine();
        
        // Pesanan 2
        System.out.print("Pesanan 2 (Nama Menu): ");
        String nama2 = sc.nextLine();
        System.out.print("Jumlah: ");
        int qty2 = sc.nextInt(); sc.nextLine();
        
        // Pesanan 3
        System.out.print("Pesanan 3 (Nama Menu): ");
        String nama3 = sc.nextLine();
        System.out.print("Jumlah: ");
        int qty3 = sc.nextInt(); sc.nextLine();
        
        // Pesanan 4
        System.out.print("Pesanan 4 (Nama Menu): ");
        String nama4 = sc.nextLine();
        System.out.print("Jumlah: ");
        int qty4 = sc.nextInt(); sc.nextLine();

        cetakStruk(nama1, qty1, nama2, qty2, nama3, qty3, nama4, qty4);
    }

    public static void cetakStruk(String n1, int q1, String n2, int q2, String n3, int q3, String n4, int q4) {
        double totalHargaItem = 0;
        String rincianPesanan = "";

        totalHargaItem += hitungSubtotal(n1, q1);
        totalHargaItem += hitungSubtotal(n2, q2);
        totalHargaItem += hitungSubtotal(n3, q3);
        totalHargaItem += hitungSubtotal(n4, q4);

        double pajak = totalHargaItem * 0.10;
        double biayaPelayanan = 20000;
        double diskon = 0;
        String infoPromo = "";

        if (totalHargaItem > 100000) {
            diskon = totalHargaItem * 0.10;
        }

        if (totalHargaItem > 50000) {
            infoPromo = "Promo: Beli 1 Gratis 1 Minuman Terpakai!\n" +
                        "Bonus 1 item minuman tambahan telah disiapkan";
        }

        double totalAkhir = (totalHargaItem - diskon) + pajak + biayaPelayanan;

        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        tampilkanBarisStruk(n1, q1);
        tampilkanBarisStruk(n2, q2);
        tampilkanBarisStruk(n3, q3);
        tampilkanBarisStruk(n4, q4);
        System.out.println("--------------------------------------");
        System.out.println("Total Harga Menu  : Rp" + totalHargaItem);
        if (diskon > 0) System.out.println("Diskon (10%)      : -Rp" + diskon);
        System.out.println("Pajak (10%)       : Rp" + pajak);
        System.out.println("Biaya Pelayanan   : Rp" + biayaPelayanan);
        System.out.println("--------------------------------------");
        System.out.println("TOTAL BAYAR       : Rp" + totalAkhir);
        if (!infoPromo.equals("")) System.out.println(infoPromo);
        System.out.println("======================================");
    }

    public static double getHarga(String nama) {
        if (nama.equalsIgnoreCase(daftarMenu[0].nama)) return daftarMenu[0].harga;
        if (nama.equalsIgnoreCase(daftarMenu[1].nama)) return daftarMenu[1].harga;
        if (nama.equalsIgnoreCase(daftarMenu[2].nama)) return daftarMenu[2].harga;
        if (nama.equalsIgnoreCase(daftarMenu[3].nama)) return daftarMenu[3].harga;
        if (nama.equalsIgnoreCase(daftarMenu[4].nama)) return daftarMenu[4].harga;
        if (nama.equalsIgnoreCase(daftarMenu[5].nama)) return daftarMenu[5].harga;
        if (nama.equalsIgnoreCase(daftarMenu[6].nama)) return daftarMenu[6].harga;
        if (nama.equalsIgnoreCase(daftarMenu[7].nama)) return daftarMenu[7].harga;
        return 0;
    }

    public static double hitungSubtotal(String nama, int qty) {
        return getHarga(nama) * qty;
    }

    public static void tampilkanBarisStruk(String nama, int qty) {
        if (qty > 0) {
            double harga = getHarga(nama);
            System.out.println(nama + " x" + qty + " : Rp" + (harga * qty));
        }
    }
}