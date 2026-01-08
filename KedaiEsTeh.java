import java.util.Scanner;
import java.text.DecimalFormat;

public class KedaiEsTeh {
    
    // Global arrays untuk menyimpan data pesanan
    static String[] namaItem = new String[10];
    static int[] jumlahItem = new int[10];
    static int[] hargaItem = new int[10];
    static int indexItem = 0;
    
    // Harga menu (constant)
    static final int HARGA_ORIGINAL = 5000;
    static final int HARGA_MELATI = 6000;
    static final int HARGA_GREENTEA = 7000;
    
    static final int HARGA_CIRENG = 3000;
    static final int HARGA_LEMPENG = 4000;
    static final int HARGA_FRIES = 5000;
    
    static Scanner input = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("#,###");
    
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   KEDAI ES TEH SEDERHANA           ║");
        System.out.println("║   Selamat Datang!                 ║");
        System.out.println("╚════════════════════════════════════╝\n");
        
        boolean lanjutTransaksi = true;
        
        do {
            indexItem = 0; // Reset untuk transaksi baru
            
            // Proses 1: Pilih Es Teh
            prosesEsTeh();
            
            // Proses 2: Pilih Snack (optional)
            prosesSnack();
            
            // Proses 3: Tampilkan total dan proses pembayaran
            tampilanTotalDanPembayaran();
            
            // Tanya apakah ingin transaksi baru
            System.out.print("\n\nApakah Anda ingin transaksi lagi? (y/n): ");
            String pilihan = input.next();
            if (!pilihan.equalsIgnoreCase("y")) {
                lanjutTransaksi = false;
            }
        } while (lanjutTransaksi);
        
        System.out.println("\n\nTerima kasih telah berbelanja di Kedai Es Teh Sederhana!");
        System.out.println("Sampai jumpa lagi! 😊\n");
    }
    
    // Method untuk proses pilih es teh
    static void prosesEsTeh() {
        System.out.println("\n┌─ MENU ES TEH ─────────────────────┐");
        System.out.println("│ 1. Es Teh Original      Rp 5.000   │");
        System.out.println("│ 2. Es Teh Melati        Rp 6.000   │");
        System.out.println("│ 3. Es Teh Green Tea     Rp 7.000   │");
        System.out.println("└───────────────────────────────────┘");
        
        System.out.print("\nPilih es teh (1-3): ");
        int pilih = input.nextInt();
        
        String namaEsTeh = "";
        int hargaEsTeh = 0;
        
        switch (pilih) {
            case 1:
                namaEsTeh = "Es Teh Original";
                hargaEsTeh = HARGA_ORIGINAL;
                break;
            case 2:
                namaEsTeh = "Es Teh Melati";
                hargaEsTeh = HARGA_MELATI;
                break;
            case 3:
                namaEsTeh = "Es Teh Green Tea";
                hargaEsTeh = HARGA_GREENTEA;
                break;
            default:
                System.out.println("Pilihan tidak valid! Menggunakan Es Teh Original.");
                namaEsTeh = "Es Teh Original";
                hargaEsTeh = HARGA_ORIGINAL;
        }
        
        inputJumlahDanTambahPesanan(namaEsTeh, hargaEsTeh);
    }
    
    // Method untuk proses pilih snack
    static void prosesSnack() {
        System.out.println("\n┌─ MENU SNACK ──────────────────────┐");
        System.out.println("│ 1. Cireng                Rp 3.000  │");
        System.out.println("│ 2. Lempeng               Rp 4.000  │");
        System.out.println("│ 3. French Fries          Rp 5.000  │");
        System.out.println("│ 0. Tidak mau snack               │");
        System.out.println("└───────────────────────────────────┘");
        
        boolean tambahSnack = true;
        do {
            System.out.print("\nPilih snack (0-3): ");
            int pilih = input.nextInt();
            
            if (pilih == 0) {
                tambahSnack = false;
            } else {
                String namaSnack = "";
                int hargaSnack = 0;
                
                switch (pilih) {
                    case 1:
                        namaSnack = "Cireng";
                        hargaSnack = HARGA_CIRENG;
                        break;
                    case 2:
                        namaSnack = "Lempeng";
                        hargaSnack = HARGA_LEMPENG;
                        break;
                    case 3:
                        namaSnack = "French Fries";
                        hargaSnack = HARGA_FRIES;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                        continue;
                }
                
                inputJumlahDanTambahPesanan(namaSnack, hargaSnack);
                
                System.out.print("\nTambah snack lagi? (y/n): ");
                String lanjut = input.next();
                if (!lanjut.equalsIgnoreCase("y")) {
                    tambahSnack = false;
                }
            }
        } while (tambahSnack);
    }
    
    // Method untuk input jumlah dan tambah ke array pesanan
    static void inputJumlahDanTambahPesanan(String nama, int harga) {
        int jumlah;
        do {
            System.out.print("Berapa jumlah " + nama + "? ");
            jumlah = input.nextInt();
            
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
            }
        } while (jumlah <= 0);
        
        namaItem[indexItem] = nama;
        jumlahItem[indexItem] = jumlah;
        hargaItem[indexItem] = harga;
        indexItem++;
    }
    
    // Method untuk tampilkan total dan proses pembayaran
    static void tampilanTotalDanPembayaran() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║         RINGKASAN PESANAN          ║");
        System.out.println("╚════════════════════════════════════╝\n");
        
        int totalHarga = 0;
        
        for (int i = 0; i < indexItem; i++) {
            int subtotal = jumlahItem[i] * hargaItem[i];
            totalHarga += subtotal;
            
            System.out.printf("%s x %d\n", namaItem[i], jumlahItem[i]);
            System.out.printf("  Harga satuan: Rp %s\n", df.format(hargaItem[i]));
            System.out.printf("  Subtotal: Rp %s\n\n", df.format(subtotal));
        }
        
        System.out.println("╔════════════════════════════════════╗");
        System.out.printf("║ TOTAL: Rp %-22s ║\n", df.format(totalHarga));
        System.out.println("╚════════════════════════════════════╝");
        
        // Proses pembayaran
        int uang;
        do {
            System.out.print("\nUang yang dibayarkan: Rp ");
            uang = input.nextInt();
            
            if (uang < totalHarga) {
                System.out.println("❌ Uang tidak cukup! Kurang Rp " + df.format(totalHarga - uang));
            }
        } while (uang < totalHarga);
        
        int kembalian = uang - totalHarga;
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.printf("║ Kembalian: Rp %-22s ║\n", df.format(kembalian));
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("\n✅ Transaksi selesai!");
    }
}
