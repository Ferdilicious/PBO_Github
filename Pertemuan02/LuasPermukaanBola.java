import java.util.Scanner;

public class LuasPermukaanBola {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jari-jari bola (r): ");
        double r = input.nextDouble();
        
        double luasPermukaan = 4 * Math.PI * r * r;
        
        System.out.println("Luas permukaan bola adalah: " + luasPermukaan);
        
        input.close();
    }
}
