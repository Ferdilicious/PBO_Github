import java.util.InputMismatchException;
import java.util.Scanner;

public class MainPengiriman {

    // METHOD VALIDASI BERAT
    public static void validasiBerat(int berat)
            throws Exception {

        if (berat < 1) {
            throw new Exception(
                "Berat barang minimal 1 kg."
            );
        }

        if (berat > 50) {
            throw new Exception(
                "Berat barang tidak boleh lebih dari 50 kg."
            );
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ARRAY OBJECT POLYMORPHISM
        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        boolean berjalan = true;

        while (berjalan) {

            try {
                System.out.println(
                    "\n===== JASA PENGIRIMAN BARANG ====="
                );

                System.out.println("1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");

                System.out.print("Pilih layanan : ");
                int pilihan = input.nextInt();

                if (pilihan == 0) {
                    berjalan = false;
                    continue;
                }

                // MENGAMBIL OBJEK DARI ARRAY
                Pengiriman pengiriman =
                        layanan[pilihan - 1];

                input.nextLine();

                System.out.print("Nama pelanggan : ");
                String nama = input.nextLine();

                System.out.print("Berat barang : ");
                int berat = input.nextInt();

                // VALIDASI BERAT
                validasiBerat(berat);

                // POLYMORPHISM
                int total = pengiriman.hitungBiaya(berat);

                // STRUK PENGIRIMAN
                System.out.println(
                    "\n===== STRUK PENGIRIMAN ====="
                );

                System.out.println(
                    "Nama pelanggan : " + nama
                );

                System.out.println(
                    "Jenis layanan : "
                    + pengiriman.getNamaLayanan()
                );

                System.out.println(
                    "Berat barang : " + berat + " kg"
                );

                System.out.println(
                    "Tarif per kg : Rp"
                    + pengiriman.getTarifPerKg()
                );

                System.out.println(
                    "Biaya tambahan : Rp"
                    + pengiriman.getBiayaTambahan()
                );

                System.out.println(
                    "Total biaya : Rp" + total
                );

                System.out.println("Transaksi berhasil.");

                // REKAPITULASI TRANSAKSI
                jumlahTransaksi++;
                totalPendapatan += total;

            } catch (InputMismatchException e) {

                System.out.println(
                    "Input harus berupa bilangan bulat."
                );

                input.nextLine();

                System.out.println("Transaksi gagal.");

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println(
                    "Pilihan layanan tidak tersedia."
                );

                System.out.println("Transaksi gagal.");

            } catch (Exception e) {

                System.out.println(e.getMessage());

                System.out.println("Transaksi gagal.");

            } finally {

                System.out.println(
                    "Proses transaksi selesai."
                );
            }
        }

        // LAPORAN AKHIR
        System.out.println("\n===== LAPORAN AKHIR =====");

        System.out.println(
            "Jumlah transaksi berhasil : "
            + jumlahTransaksi
        );

        System.out.println(
            "Total pendapatan : Rp"
            + totalPendapatan
        );

        System.out.println(
            "Terima kasih. Program selesai."
        );

        input.close();
    }
}
