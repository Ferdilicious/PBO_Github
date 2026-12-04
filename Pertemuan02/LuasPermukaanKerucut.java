import java.util.Scanner;

public class LuasPermukaanKerucut {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari (r): ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi (t): ");
        double t = input.nextDouble();

        double volume = Math.PI * r * r * t;
        double luasPermukaan = 2 * Math.PI * r * (r + t);

        System.out.println("Volume Tabung = " + volume);
        System.out.println("Luas Permukaan Tabung = " + luasPermukaan);
    }
}
