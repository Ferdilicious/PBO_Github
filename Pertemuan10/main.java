import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Hewan hewan = null;

        System.out.println("=== PROGRAM DATA HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Kelelawar");
        System.out.println("3. Kuda");

        System.out.print("Pilih hewan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama hewan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur hewan: ");
        int umur = input.nextInt();

        switch (pilihan) {
            case 1:
                hewan = new Kucing(nama, umur);
                break;

            case 2:
                hewan = new Kelelawar(nama, umur);
                break;

            case 3:
                hewan = new Kuda(nama, umur);
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
        }

        hewan.setNama(nama);
        hewan.setUmur(umur);

        System.out.println("\n=== DATA HEWAN ===");
        System.out.println("Nama Hewan : " + hewan.getNama());
        System.out.println("Umur Hewan : " + hewan.getUmur() + " tahun");

        System.out.println("\n=== PERILAKU HEWAN ===");
        hewan.tidur();

        input.close();
    }
}