public class Hewan {
    private String nama;
    private int umur;

    public Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Getter Nama
    public String getNama() {
        return nama;
    }
    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    //Getter Umur
    public int getUmur() {
        return umur;
    }

    //Setter
    public void setUmur(int umur) {
        this.umur = umur;
    }

    // Method Protected
    protected void tidur() {
        System.out.println("Hewan sedang tidur");
    }
}
