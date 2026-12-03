import java.util.Scanner;

public class SistemManajemenVoucherHospot {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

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

        durasi = ManajemenVoucher.hitungDurasi(pilihan);
        harga = ManajemenVoucher.hitungHarga(pilihan);

        if (harga > 0) {

            // Constructor: membuat objek voucher
            Voucher voucher = new Voucher("Ferdi", 2, 5000);

            // Setter: mengatur nilai atribut
            voucher.setNama(nama);
            voucher.setDurasi(durasi);
            voucher.setHarga(harga);

            // Getter: mengambil data dari objek
            Transaksi.tampilkanVoucher(
                voucher.getNama(),
                voucher.getDurasi(),
                voucher.getHarga()
            );

            // Perulangan tambah durasi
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

                durasiTambah =
                    ManajemenVoucher.hitungDurasi(pilihanTambah);

                hargaTambah =
                    ManajemenVoucher.hitungHarga(pilihanTambah);

                if (hargaTambah > 0) {
                    durasi = ManajemenVoucher.tambahDurasi(
                        durasi, durasiTambah
                    );

                    harga = harga + hargaTambah;

                    // Memperbarui objek menggunakan setter
                    voucher.setDurasi(durasi);
                    voucher.setHarga(harga);

                    // Menampilkan data terbaru menggunakan getter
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

            Transaksi.tampilkanVoucher(
                voucher.getNama(),
                voucher.getDurasi(),
                voucher.getHarga()
            );
        } else {
            System.out.println("Pilihan voucher tidak valid.");
        }
        input.close();
    }
}