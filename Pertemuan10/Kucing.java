public class Kucing extends Hewan {

    public Kucing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    protected void tidur() {
        System.out.println("Kucing tidur di atas sofa");
    }
}
