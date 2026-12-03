/*
 * PROJECT UTS PERORANGAN - ALGORITMA PEMROGRAMAN
 * Program Studi : Teknik Elektro
 * Nama / NIM    : Raden Panji Ahmad Amirullah Palembang
 * Judul         : Program Kasir Toko Sederhana Berbasis Menu
 * Bahasa        : Java (aplikasi console)
 *
 * Fitur:
 *   1. Hitung belanja (subtotal, diskon, total bayar, kembalian)
 *   2. Bagi tagihan untuk beberapa orang (patungan)
 *   3. Cek diskon berdasarkan total belanja
 *   4. Informasi program
 *   5. Keluar
 */
import java.util.Locale;
import java.util.Scanner;

public class ProgramKasir {

    // ===== Konstanta =====
    static final int MIN_BARANG = 1;          // jumlah jenis barang minimum
    static final int MAKS_BARANG = 10;        // jumlah jenis barang maksimum
    static final int MAKS_JUMLAH = 100;       // jumlah per barang maksimum
    static final int MAKS_ORANG = 50;         // jumlah orang maksimum (patungan)

    static final double BATAS_DISKON_1 = 100000;   // total >= 100.000 -> diskon 2%
    static final double BATAS_DISKON_2 = 200000;   // total >= 200.000 -> diskon 5%
    static final double BATAS_DISKON_3 = 500000;   // total >= 500.000 -> diskon 10%

    static final Scanner sc = new Scanner(System.in);

    // ==================================================================
    //  FUNGSI BANTU INPUT (dengan validasi)
    // ==================================================================

    /** Membaca satu baris input. Jika input habis, program dihentikan dengan rapi. */
    static String bacaBaris() {
        if (!sc.hasNextLine()) {
            throw new IllegalStateException("Input berakhir.");
        }
        return sc.nextLine().trim();
    }

    /** Membaca bilangan desimal tidak negatif; diulang sampai input valid. */
    static double bacaAngka(String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris().replace(',', '.');
            double nilai;
            try {
                nilai = Double.parseDouble(teks);
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Input harus berupa angka. Silakan ulangi.");
                continue;
            }
            if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                System.out.println("  [ERROR] Nilai tidak valid. Silakan ulangi.");
            } else if (nilai < 0) {
                System.out.println("  [ERROR] Nilai tidak boleh negatif. Silakan ulangi.");
            } else {
                return nilai;
            }
        }
    }

    /** Membaca bilangan bulat dalam rentang [min, maks]; diulang sampai valid. */
    static int bacaInt(String prompt, int min, int maks) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris();
            try {
                int nilai = Integer.parseInt(teks);
                if (nilai >= min && nilai <= maks) {
                    return nilai;
                }
                System.out.println("  [ERROR] Nilai harus antara " + min + " dan " + maks + ". Silakan ulangi.");
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Input harus berupa bilangan bulat. Silakan ulangi.");
            }
        }
    }

    /** Membaca teks (nama barang) yang tidak boleh kosong. */
    static String bacaTeks(String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("  [ERROR] Nama tidak boleh kosong. Silakan ulangi.");
        }
    }

    static void jedaEnter() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        bacaBaris();
    }

    /** Mengubah angka menjadi format rupiah, contoh: Rp1.250.000 */
    static String rupiah(double nilai) {
        return "Rp" + String.format(Locale.US, "%,.0f", nilai).replace(',', '.');
    }

    // ==================================================================
    //  FUNGSI PERHITUNGAN
    // ==================================================================

    /** Menentukan persentase diskon berdasarkan total belanja. */
    static int hitungPersenDiskon(double total) {
        if (total >= BATAS_DISKON_3) {
            return 10;
        } else if (total >= BATAS_DISKON_2) {
            return 5;
        } else if (total >= BATAS_DISKON_1) {
            return 2;
        } else {
            return 0;
        }
    }

    // ==================================================================
    //  TAMPILAN MENU
    // ==================================================================

    static void tampilkanMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("     KASIR TOKO SEDERHANA");
        System.out.println("====================================");
        System.out.println("1. Hitung belanja");
        System.out.println("2. Bagi tagihan (patungan)");
        System.out.println("3. Cek diskon");
        System.out.println("4. Informasi program");
        System.out.println("5. Keluar");
    }

    /** Mengembalikan pilihan menu, atau -1 jika bukan bilangan bulat. */
    static int bacaPilihanMenu() {
        System.out.print("Pilih menu (1-5) : ");
        try {
            return Integer.parseInt(bacaBaris());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ==================================================================
    //  MENU 1 : HITUNG BELANJA
    // ==================================================================

    static void hitungBelanja() {
        System.out.println("\n--- 1. HITUNG BELANJA ---");
        int n = bacaInt("Jumlah jenis barang (" + MIN_BARANG + "-" + MAKS_BARANG + ") : ",
                        MIN_BARANG, MAKS_BARANG);

        String[] nama = new String[n];
        double[] harga = new double[n];
        int[] jumlah = new int[n];
        double[] subtotal = new double[n];

        // Perulangan: input data setiap barang
        for (int i = 0; i < n; i++) {
            System.out.println("Barang ke-" + (i + 1));
            nama[i] = bacaTeks("  Nama barang            : ");
            harga[i] = bacaAngka("  Harga satuan (Rp)      : ");
            jumlah[i] = bacaInt("  Jumlah (1-" + MAKS_JUMLAH + ")          : ", 1, MAKS_JUMLAH);
            subtotal[i] = harga[i] * jumlah[i];
        }

        // Menghitung total dan mencari barang dengan subtotal terbesar
        double total = 0;
        int idxMaks = 0;
        for (int i = 0; i < n; i++) {
            total += subtotal[i];
            if (subtotal[i] > subtotal[idxMaks]) {
                idxMaks = i;
            }
        }

        int persen = hitungPersenDiskon(total);
        double diskon = total * persen / 100.0;
        double totalBayar = total - diskon;

        // Struk belanja
        System.out.println("\n========== STRUK BELANJA ==========");
        for (int i = 0; i < n; i++) {
            System.out.printf(Locale.US, "%d. %-12s %s x %d = %s%n",
                    i + 1, nama[i], rupiah(harga[i]), jumlah[i], rupiah(subtotal[i]));
        }
        System.out.println("-----------------------------------");
        System.out.println("Total belanja     : " + rupiah(total));
        System.out.println(String.format("%-18s: ", "Diskon (" + persen + "%)") + rupiah(diskon));
        System.out.println("Total bayar       : " + rupiah(totalBayar));
        System.out.println("Subtotal terbesar : " + nama[idxMaks] + " (" + rupiah(subtotal[idxMaks]) + ")");

        // Pembayaran: ulangi sampai uang yang dibayar cukup
        double uang = bacaAngka("Uang dibayar (Rp) : ");
        while (uang < totalBayar) {
            System.out.println("  [ERROR] Uang kurang " + rupiah(totalBayar - uang) + ". Silakan ulangi.");
            uang = bacaAngka("Uang dibayar (Rp) : ");
        }
        System.out.println("Kembalian         : " + rupiah(uang - totalBayar));
        System.out.println("Terima kasih telah berbelanja!");
    }

    // ==================================================================
    //  MENU 2 : BAGI TAGIHAN (PATUNGAN)
    // ==================================================================

    static void bagiTagihan() {
        System.out.println("\n--- 2. BAGI TAGIHAN ---");
        double tagihan = bacaAngka("Total tagihan (Rp)         : ");
        int orang = bacaInt("Jumlah orang (0-" + MAKS_ORANG + ")    : ", 0, MAKS_ORANG);

        // Validasi pembagian dengan nol
        if (orang == 0) {
            System.out.println("  [ERROR] Pembagian dengan nol: jumlah orang harus minimal 1. Perhitungan dibatalkan.");
            return;
        }

        long tagihanBulat = Math.round(tagihan);
        long perOrang = tagihanBulat / orang;     // pembagian bilangan bulat
        long sisa = tagihanBulat % orang;         // sisa pembagian

        System.out.println("\n--- HASIL ---");
        System.out.println("Total tagihan   : " + rupiah(tagihanBulat));
        System.out.println("Jumlah orang    : " + orang);
        System.out.println("Bayar per orang : " + rupiah(perOrang));
        System.out.println("Sisa (rupiah)   : " + rupiah(sisa));
        if (sisa > 0) {
            System.out.println("Catatan         : sisa dapat dibayar oleh salah satu orang.");
        } else {
            System.out.println("Catatan         : tagihan terbagi rata.");
        }
    }

    // ==================================================================
    //  MENU 3 : CEK DISKON
    // ==================================================================

    static void cekDiskon() {
        System.out.println("\n--- 3. CEK DISKON ---");
        double total = bacaAngka("Total belanja (Rp) : ");
        int persen = hitungPersenDiskon(total);
        double diskon = total * persen / 100.0;

        System.out.println("\n--- HASIL ---");
        System.out.println("Diskon yang didapat : " + persen + "% (" + rupiah(diskon) + ")");
        System.out.println("Total bayar         : " + rupiah(total - diskon));

        // Informasi selisih belanja menuju tingkat diskon berikutnya
        if (total < BATAS_DISKON_1) {
            System.out.println("Tambah belanja " + rupiah(BATAS_DISKON_1 - total) + " untuk diskon 2%.");
        } else if (total < BATAS_DISKON_2) {
            System.out.println("Tambah belanja " + rupiah(BATAS_DISKON_2 - total) + " untuk diskon 5%.");
        } else if (total < BATAS_DISKON_3) {
            System.out.println("Tambah belanja " + rupiah(BATAS_DISKON_3 - total) + " untuk diskon 10%.");
        } else {
            System.out.println("Anda sudah mendapat diskon tertinggi (10%).");
        }
    }

    // ==================================================================
    //  MENU 4 : INFORMASI PROGRAM
    // ==================================================================

    static void informasiProgram() {
        System.out.println("\n--- 4. INFORMASI PROGRAM ---");
        System.out.println("Judul   : Program Kasir Toko Sederhana");
        System.out.println("Bahasa  : Java (console)");
        System.out.println("Diskon  : total >= Rp100.000 -> 2%");
        System.out.println("          total >= Rp200.000 -> 5%");
        System.out.println("          total >= Rp500.000 -> 10%");
        System.out.println("Batas   : jenis barang 1-10, jumlah per barang 1-100, patungan 1-50 orang");
        System.out.println("Catatan : harga dalam rupiah, boleh memakai titik atau koma untuk desimal.");
    }

    // ==================================================================
    //  PROGRAM UTAMA
    // ==================================================================

    public static void main(String[] args) {
        int pilihan = 0;
        try {
            do {
                tampilkanMenu();
                pilihan = bacaPilihanMenu();

                switch (pilihan) {
                    case 1:
                        hitungBelanja();
                        jedaEnter();
                        break;
                    case 2:
                        bagiTagihan();
                        jedaEnter();
                        break;
                    case 3:
                        cekDiskon();
                        jedaEnter();
                        break;
                    case 4:
                        informasiProgram();
                        jedaEnter();
                        break;
                    case 5:
                        System.out.println("\nTerima kasih. Program selesai.");
                        break;
                    default:
                        System.out.println("  [ERROR] Pilihan menu tidak valid. Masukkan angka 1 sampai 5.");
                }
            } while (pilihan != 5);
        } catch (IllegalStateException e) {
            System.out.println("\nInput berakhir. Program ditutup.");
        }
    }
}
