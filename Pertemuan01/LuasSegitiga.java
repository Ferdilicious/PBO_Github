public class LuasSegitiga {
    // Fungsi
    static double hitungLuasSegitiga(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }
    public static void main(String[]args){
        double alas = 20;
        double tinggi = 10;
        double luas = hitungLuasSegitiga(alas, tinggi);
        System.out.println("Alas = " + alas +", Tinggi = " + tinggi  );
        System.out.println("Luas Segitiga = " + luas);
    }
}
