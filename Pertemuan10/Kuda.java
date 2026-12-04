public class Kuda extends Hewan {

    public Kuda(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    protected void tidur() {
        System.out.println("Kuda beristirahat sambil berdiri");
    }
}