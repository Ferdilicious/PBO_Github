import java.util.Scanner;
public class Kerucut {
    public static void main(String[] agrs) {
    Scanner text = new Scanner(System.in);
        
        System.out.print("Masukan jari jari: ");
        double r = text.nextDouble();

        System.out.print("Masukan tinggi: ");
        double t = text.nextDouble();

        double volumeKerucut = (Math.PI * Math.pow (r,2) * t) / 3;

        System.out.println ("Volume Kerucut: " +volumeKerucut);

        text.close();
}
}
