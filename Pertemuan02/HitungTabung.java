public class HitungTabung {
    public static void main(String[]agrs){
        double jariJari = 7.0;
        double tinggi = 10.0;
        double phi = Math.PI;

        double volume = phi * (jariJari * jariJari) * tinggi;

        double luasPermukaan = 2 * phi * jariJari * (jariJari + tinggi);

        System.out.println("Jari jari = " + jariJari);
        System.out.println("Tinggi = " + tinggi);
        System.out.println("Volume " + volume);
        System.out.println("Luas Permukaan"+ luasPermukaan);
    }
}