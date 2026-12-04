import java.util.Scanner;

public class SistemManajemenVoucherHospot {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        int pilihan;
        int pilihanTambah;
        int jenisVoucher;
        int durasi;
        int durasiTambah;
        double harga;
        double hargaTambah;

        System.out.print("Masukkan nama pengguna: ");
        nama = input.nextLine();


        //Tambahkan Looping di akhir sistem supaya pengguna bisa di input laagi
        // Menu jenis voucher
        System.out.println("===================================");
        System.out.println("       JENIS VOUCHER HOTSPOT       ");
        System.out.println("===================================");
        System.out.println("1. Voucher Reguler"); //tambahkan informasi kecepatan mbps
        System.out.println("2. Voucher VIP"); //VIP jadi ada 2 jenis jadi VIP dan VIP Plus, jadi ketika pilih 2.Vocuher VIP nanti ada pilihan mau VIP biasa atau VIP Plus
        System.out.println("3. Voucher VIP Plus"); //yang VIP PLUS tambahkan informasi jenis sinyal seperti 5G
        System.out.println("4. Voucher Spesial");
        System.out.println("===================================");
        System.out.print("Pilih jenis voucher: ");

        jenisVoucher = input.nextInt();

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

            // Membuat objek berdasarkan jenis voucher
            Voucher voucher;

            switch (jenisVoucher) {

                case 1:
                    voucher = new VoucherReguler(
                        nama, durasi, harga
                    );
                    break;

                case 2:
                    voucher = new VoucherVIP(
                        nama, durasi, harga
                    );
                    break;

                case 3:
                    voucher = new VoucherVIPPlus(
                        nama, durasi, harga
                    );
                    break;

                case 4:
                    voucher = new VoucherSpesial(
                        nama, durasi, harga
                    );
                    break;

                default:
                    System.out.println("Jenis voucher tidak valid.");
                    input.close();
                    return;
            }

            // Setter
            voucher.setNama(nama);
            voucher.setDurasi(durasi);
            voucher.setHarga(harga);

            // Getter
            Transaksi.tampilkanVoucher(
                voucher.getNama(),
                voucher.getDurasi(),
                voucher.getHarga()
            );

            // Menampilkan fasilitas sesuai jenis voucher
            switch (jenisVoucher) {

                case 1:
                    ((VoucherReguler) voucher).tampilkanJenis();
                    break;

                case 2:
                    ((VoucherVIP) voucher).tampilkanJenis();
                    break;

                case 3:
                    ((VoucherVIPPlus) voucher).tampilkanFasilitas();
                    break;

                case 4:
                    ((VoucherSpesial) voucher).tampilkanPromo();
                    ((VoucherSpesial) voucher).tampilkanBonus();
                    break;
            }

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

                    voucher.setDurasi(durasi);
                    voucher.setHarga(harga);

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
