public class Transaksi {

    public static void tampilkanVoucher(
            String nama, int durasi, double harga) {

        System.out.println("===================================");
        System.out.println("         DETAIL TRANSAKSI          ");
        System.out.println("===================================");
        System.out.println("Nama Pengguna : " + nama);
        System.out.println("Durasi Voucher: " + durasi + " jam");
        System.out.println("Total Harga   : Rp" + harga);
    }
}
