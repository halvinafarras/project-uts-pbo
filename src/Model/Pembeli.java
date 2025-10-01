package Model;

public class Pembeli {
    private String nama;
    private int umur;

    public Pembeli(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }
}
