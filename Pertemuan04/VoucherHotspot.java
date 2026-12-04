//Pertemuan 1 : Introducing to OOP 
//Pertemuan 2 : Tipe data, variabel, method, ekspresi  
//Pertemuan 3 : control statment 
//Pertemuan 4 : Function dan parameter 
 
import java.util.Scanner; 
 
public class VoucherHotspot { 
    // Function untuk menentukan harga voucher 
    public static double hitungHarga(int pilihan) { 
        switch (pilihan) { 
            case 1: 
                return 5000; 
            case 2: 
                return 10000; 
            case 3: 
                return 15000; 
            case 4: 
                return 20000; 
            default: 
                return 0; 
        } 
    } 
 
    // Function untuk menentukan durasi voucher 
    public static int hitungDurasi(int pilihan) { 
        switch (pilihan) { 
            case 1: 
                return 1; 
            case 2: 
                return 3; 
            case 3: 
                return 6; 
            case 4: 
                return 12; 
            default: 
                return 0; 
        } 
    } 
 
    // Function untuk menampilkan detail voucher 
    public static void tampilkanVoucher( 
            String nama, int durasi, double harga) { 
 
        System.out.println("\n================================"); 
        System.out.println("        DETAIL VOUCHER"); 
        System.out.println("================================"); 
        System.out.println("Nama pengguna : " + nama); 
        System.out.println("Durasi        : " + durasi + " jam"); 
        System.out.println("Harga         : Rp" + harga); 
        System.out.println("================================"); 
    } 
 
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in); 
 
        // Pertemuan 1: Tipe data dan variabel 
        String nama; 
        int pilihan; 
        int durasi; 
        double harga; 
 
        System.out.println("================================"); 
        System.out.println("       VOUCHER HOTSPOT"); 
        System.out.println("================================"); 
 
        System.out.print("Masukkan nama pengguna: "); 
        nama = input.nextLine(); 
 
        // Pertemuan 2: Control statement 
        System.out.println("\nPilihan Paket Voucher:"); 
        System.out.println("1. 1 Jam  - Rp5000"); 
        System.out.println("2. 3 Jam  - Rp10000"); 
        System.out.println("3. 6 Jam  - Rp15000"); 
        System.out.println("4. 12 Jam - Rp20000"); 
 
        System.out.print("Pilih paket (1-4): "); 
        pilihan = input.nextInt(); 
 
        // Pertemuan 3: Memanggil function dengan parameter 
        harga = hitungHarga(pilihan); 
        durasi = hitungDurasi(pilihan); 
 
        if (harga > 0) { 
            tampilkanVoucher(nama, durasi, harga); 
        } else { 
            System.out.println("Pilihan paket tidak valid."); 
        } 
 
        input.close(); 
    }
}