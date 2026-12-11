public class Soal2 {
    public static void main(String[] args) {

        // 1. ArithmeticException
        try {
            int hasil = 15 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException");
        }

        // 2. NullPointerException
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        }

        // 3. NumberFormatException
        try {
            int nilai = Integer.parseInt("sepuluh");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException");
        }

        // 4. ArrayIndexOutOfBoundsException
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
        }
    }
}