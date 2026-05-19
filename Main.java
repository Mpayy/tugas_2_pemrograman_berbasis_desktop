import java.util.Scanner;

// Kelas Menu untuk merepresentasikan data makanan/minuman
class Menu {
    String nama;
    double harga;
    String kategori;

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

// Kelas Pesanan untuk menampung pesanan pelanggan
class Pesanan {
    Menu menu;
    int jumlah;

    public Pesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }
}

public class Main {
    private static Menu[] daftarMenu = new Menu[100];
    private static int jumlahMenu = 0;

    public static void main(String[] args) {
        // Inisialisasi Data Awal (Minimal 4 menu per kategori)
        daftarMenu[jumlahMenu++] = new Menu("Nasi Padang", 25000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Sate Ayam", 20000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Soto Daging", 18000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Ayam Bakar", 22000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Es Teh Manis", 5000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Es Jeruk", 6000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Jus Alpukat", 10000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Kopi Susu", 8000, "Minuman");

        Scanner scanner = new Scanner(System.in);
        String pilihan;

        // Menggunakan perulangan do-while untuk Menu Utama Aplikasi
        do {
            System.out.println("\n==================================");
            System.out.println("     APLIKASI RESTORAN JAYA       ");
            System.out.println("==================================");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pemilik (Manajemen Resto)");
            System.out.println("3. Keluar Aplikasi");
            System.out.print("Pilih Akses (1-3): ");
            pilihan = scanner.nextLine();

            // Menggunakan struktur keputusan switch-case sesuai materi Sesi 5
            switch (pilihan) {
                case "1":
                    menuPelanggan(scanner);
                    break;
                case "2":
                    menuPemilik(scanner);
                    break;
                case "3":
                    System.out.println("Terima kasih! Keluar dari sistem...");
                    break;
                default:
                    System.out.println("Pilihan salah! Sistem akan meminta input kembali.");
            }
        } while (!pilihan.equals("3"));
    }

    // Mengelompokkan tampilan menu berdasarkan kategori memakai loop FOR
    private static void tampilkanMenuRestoran() {
        System.out.println("\n--- DAFTAR MENU MAKANAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Makanan")) {
                System.out.printf("%d. %-15s | Rp %,.0f\n", (i + 1), daftarMenu[i].nama, daftarMenu[i].harga);
            }
        }
        System.out.println("\n--- DAFTAR MENU MINUMAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Minuman")) {
                System.out.printf("%d. %-15s | Rp %,.0f\n", (i + 1), daftarMenu[i].nama, daftarMenu[i].harga);
            }
        }
    }

    private static void menuPelanggan(Scanner scanner) {
        Pesanan[] keranjang = new Pesanan[100];
        int totalItemDipesan = 0;

        // Perulangan WHILE untuk pemesanan tidak terbatas hingga mengetik 'selesai'
        while (true) {
            tampilkanMenuRestoran();
            System.out.print("\nKetik nomor menu untuk memesan atau ketik 'selesai': ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("selesai")) {
                if (totalItemDipesan == 0) {
                    System.out.println("Keranjang kosong! Silakan pesan makanan terlebih dahulu.");
                    continue;
                }
                break;
            }

            int nomorMenu;
            try {
                nomorMenu = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Harus nomor menu atau kata 'selesai'.");
                continue;
            }

            if (nomorMenu < 1 || nomorMenu > jumlahMenu) {
                System.out.println("Nomor menu tidak terdaftar! Silakan input kembali.");
                continue;
            }

            System.out.print("Masukkan Jumlah Pesanan: ");
            int jumlah;
            try {
                jumlah = Integer.parseInt(scanner.nextLine());
                if (jumlah <= 0)
                    throw new Exception();
            } catch (Exception e) {
                System.out.println("Jumlah harus berupa angka bulat positif!");
                continue;
            }

            keranjang[totalItemDipesan++] = new Pesanan(daftarMenu[nomorMenu - 1], jumlah);
            System.out.println("Berhasil menambahkan ke keranjang!");
        }

        hitungDanCetakStruk(keranjang, totalItemDipesan);
    }

    private static void hitungDanCetakStruk(Pesanan[] keranjang, int totalItem) {
        double totalBelanja = 0;
        boolean punyaMinuman = false;
        String namaBonusMinuman = "";

        System.out.println("\n==========================================");
        System.out.println("             STRUK PEMBAYARAN             ");
        System.out.println("==========================================");

        // Perulangan FOR-EACH untuk menghitung biaya item
        for (int i = 0; i < totalItem; i++) {
            Pesanan p = keranjang[i];
            double subTotal = p.menu.harga * p.jumlah;
            totalBelanja += subTotal;
            System.out.printf("%-18s x%d   Rp %,.0f\n", p.menu.nama, p.jumlah, subTotal);

            if (p.menu.kategori.equalsIgnoreCase("Minuman") && !punyaMinuman) {
                punyaMinuman = true;
                namaBonusMinuman = p.menu.nama;
            }
        }

        System.out.println("------------------------------------------");
        System.out.printf("Subtotal Item         : Rp %,.0f\n", totalBelanja);

        // Rumus Struktur Keputusan untuk Diskon & Penawaran khusus
        double diskon = 0;
        if (totalBelanja > 100000) {
            diskon = totalBelanja * 0.10;
            System.out.printf("Diskon Belanja (10%%)  : -Rp %,.0f\n", diskon);
        }

        double setelahDiskon = totalBelanja - diskon;

        if (totalBelanja > 50000 && punyaMinuman) {
            System.out.println("[PROMO]: Beli 1 Gratis 1 Minuman Aktif!");
            System.out.println("         -> Gratis 1 " + namaBonusMinuman);
        }

        double pajak = setelahDiskon * 0.10;
        double pelayanan = 20000;
        double grandTotal = setelahDiskon + pajak + pelayanan;

        System.out.printf("Pajak PB1 (10%%)       : Rp %,.0f\n", pajak);
        System.out.printf("Biaya Pelayanan       : Rp %,.0f\n", pelayanan);
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL PEMBAYARAN      : Rp %,.0f\n", grandTotal);
        System.out.println("==========================================");
    }

    private static void menuPemilik(Scanner scanner) {
        while (true) {
            System.out.println("\n--- MENU MANAJEMEN PEMILIK RESTO ---");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu Restoran");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih Opsi (1-4): ");
            String opsi = scanner.nextLine();

            if (opsi.equals("1")) {
                System.out.print("Berapa variasi menu baru yang ingin ditambah sekaligus? ");
                int banyak;
                try {
                    banyak = Integer.parseInt(scanner.nextLine());
                } catch (Exception e) {
                    continue;
                }

                for (int i = 0; i < banyak; i++) {
                    System.out.print("Masukkan Nama Menu Baru: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Harga Menu Baru: ");
                    double harga = Double.parseDouble(scanner.nextLine());
                    System.out.print("Masukkan Kategori (Makanan/Minuman): ");
                    String kat = scanner.nextLine();
                    daftarMenu[jumlahMenu++] = new Menu(nama, harga, kat);
                }
                System.out.println("Semua menu baru berhasil ditambahkan!");
            } else if (opsi.equals("2")) {
                tampilkanMenuRestoran();
                System.out.print("Pilih nomor menu yang akan diubah harganya: ");
                int no = Integer.parseInt(scanner.nextLine()) - 1;
                System.out.print("Masukkan harga baru: ");
                double hargaBaru = Double.parseDouble(scanner.nextLine());

                System.out.print("Apakah Anda yakin? (Ya/Tidak): ");
                if (scanner.nextLine().equalsIgnoreCase("Ya")) {
                    daftarMenu[no].harga = hargaBaru;
                    System.out.println("Harga berhasil diperbarui!");
                }
            } else if (opsi.equals("3")) {
                tampilkanMenuRestoran();
                System.out.print("Pilih nomor menu yang akan dihapus: ");
                int no = Integer.parseInt(scanner.nextLine()) - 1;

                System.out.print("Apakah Anda yakin ingin menghapus? (Ya/Tidak): ");
                if (scanner.nextLine().equalsIgnoreCase("Ya")) {
                    // Logika menghapus elemen Array statis dengan menggeser indeks ke kiri
                    for (int i = no; i < jumlahMenu - 1; i++) {
                        daftarMenu[i] = daftarMenu[i + 1];
                    }
                    jumlahMenu--;
                    System.out.println("Menu berhasil dihapus!");
                }
            } else if (opsi.equals("4")) {
                break; // Kembali ke parent menu
            } else {
                System.out.println("Opsi salah! Masukkan kembali.");
            }
        }
    }
}