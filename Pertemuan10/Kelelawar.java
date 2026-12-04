public class Kelelawar extends Hewan {

    public Kelelawar(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    protected void tidur() {
        System.out.println("Kelelawar tidur dengan posisi terbalik");
    }
}