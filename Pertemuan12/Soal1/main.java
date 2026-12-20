import java.util.Scanner;
import java.util.InputMismatchException;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih : Kucing");
            } else if (pilihan == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih : Anjing");
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
                return;
            }

            System.out.print("Suara hewan : ");
            hewan.suara();

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        } finally {
            input.close();
        }
    }
}
