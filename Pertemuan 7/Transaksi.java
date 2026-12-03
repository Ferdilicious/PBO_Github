public class Transaksi {

    // A Typical Calling Sequence:
    // Method ini dipanggil dari program utama.
    public static void tampilkanVoucher(
            String nama, int durasi, double harga) {

        // Call Frames:
        // Parameter nama, durasi, dan harga digunakan
        // selama method tampilkanVoucher berjalan.

        // Reference Variables:
        // nama merupakan variabel referensi String.
        // durasi dan harga merupakan variabel primitif.

        System.out.println("===================================");
        System.out.println("         DETAIL TRANSAKSI          ");
        System.out.println("===================================");
        System.out.println("Nama Pengguna : " + nama);
        System.out.println("Durasi Voucher: " + durasi + " jam");
        System.out.println("Total Harga   : Rp" + harga);
    }
}