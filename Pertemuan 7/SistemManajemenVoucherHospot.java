import java.util.Scanner;

public class SistemManajemenVoucherHospot {

    public static void main(String[] args) {

        // =====================================
        // CALL FRAMES - REFERENCE VARIABLES
        // =====================================

        // input menyimpan referensi ke objek Scanner.
        Scanner input = new Scanner(System.in);

        // =====================================
        // CALL FRAMES - SIMPLE VARIABLES
        // =====================================

        // Variabel lokal disimpan dalam stack frame main().
        String nama;
        int pilihan;
        int pilihanTambah;
        int durasi;
        int durasiTambah;
        double harga;
        double hargaTambah;

        System.out.print("Masukkan nama pengguna: ");
        nama = input.nextLine();

        System.out.println("===================================");
        System.out.println("          VOUCHER HOTSPOT          ");
        System.out.println("===================================");
        System.out.println("1. Rp5.000  - 2 Jam");
        System.out.println("2. Rp8.000  - 6 Jam");
        System.out.println("3. Rp10.000 - 8 Jam");
        System.out.println("4. Rp12.000 - 10 Jam");
        System.out.println("===================================");
        System.out.print("Pilih voucher awal (1-4): ");

        pilihan = input.nextInt();

        // =====================================
        // A TYPICAL CALLING SEQUENCE
        // =====================================

        // 1. main() memanggil hitungDurasi().
        // 2. hitungDurasi() menerima pilihan.
        // 3. Method mengembalikan hasil ke main().
        durasi = ManajemenVoucher.hitungDurasi(pilihan);

        // 4. main() memanggil hitungHarga().
        // 5. hitungHarga() mengembalikan harga ke main().
        harga = ManajemenVoucher.hitungHarga(pilihan);

        if (harga > 0) {

            // =====================================
            // CALL FRAMES - REFERENCE VARIABLES
            // =====================================

            // Objek Voucher dibuat di heap memory.
            // Variabel voucher menyimpan referensi objek.
            Voucher voucher = new Voucher(nama, durasi, harga);

            // Setter memperbarui atribut objek Voucher.
            voucher.setNama(nama);
            voucher.setDurasi(durasi);
            voucher.setHarga(harga);

            // Getter mengambil data dari objek Voucher.
            // Nilainya dikirim sebagai parameter ke Transaksi.
            Transaksi.tampilkanVoucher(
                voucher.getNama(),
                voucher.getDurasi(),
                voucher.getHarga()
            );

            // =====================================
            // PERULANGAN TAMBAH DURASI
            // =====================================

            do {
                System.out.println("===================================");
                System.out.println("       TAMBAH DURASI VOUCHER       ");
                System.out.println("===================================");
                System.out.println("0. Selesai menambah durasi");
                System.out.println("1. Rp5.000  - Tambahan 2 Jam");
                System.out.println("2. Rp8.000  - Tambahan 6 Jam");
                System.out.println("3. Rp10.000 - Tambahan 8 Jam");
                System.out.println("4. Rp12.000 - Tambahan 10 Jam");
                System.out.println("===================================");
                System.out.print("Pilih tambahan (0-4): ");

                pilihanTambah = input.nextInt();

                if (pilihanTambah == 0) {
                    break;
                }

                // Memanggil method untuk menghitung tambahan.
                durasiTambah =
                    ManajemenVoucher.hitungDurasi(pilihanTambah);

                hargaTambah =
                    ManajemenVoucher.hitungHarga(pilihanTambah);

                if (hargaTambah > 0) {

                    // A Typical Calling Sequence:
                    // main() memanggil tambahDurasi().
                    // Hasilnya dikembalikan ke variabel durasi.
                    durasi = ManajemenVoucher.tambahDurasi(
                        durasi, durasiTambah
                    );

                    // Simple Variables:
                    // Harga baru dihitung menggunakan nilai double.
                    harga = harga + hargaTambah;

                    // Memperbarui objek Voucher yang sama.
                    voucher.setDurasi(durasi);
                    voucher.setHarga(harga);

                    // Memanggil method untuk menampilkan data baru.
                    Transaksi.tampilkanVoucher(
                        voucher.getNama(),
                        voucher.getDurasi(),
                        voucher.getHarga()
                    );

                } else {
                    System.out.println(
                        "Pilihan tambahan tidak valid."
                    );
                }

            } while (true);

            System.out.println("TRANSAKSI SELESAI");

            // Menampilkan kondisi terakhir objek Voucher.
            Transaksi.tampilkanVoucher(
                voucher.getNama(),
                voucher.getDurasi(),
                voucher.getHarga()
            );

        } else {
            System.out.println("Pilihan voucher tidak valid.");
        }

        // Menutup Scanner setelah selesai digunakan.
        input.close();
    }
}