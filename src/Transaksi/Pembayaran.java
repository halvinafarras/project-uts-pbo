package Transaksi;

public class Pembayaran implements CetakStruk {
    private double total;

    public Pembayaran(double total) {
        this.total = total;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public void cetakStruk(String nama, int umur, String film, String jenisTiket, int jumlah) {
        System.out.println("\n====== STRUK PEMBAYARAN ======");
        System.out.println("Nama Pembeli : " + nama);
        System.out.println("Umur         : " + umur);
        System.out.println("Film         : " + film);
        System.out.println("Jenis Tiket  : " + jenisTiket);
        System.out.println("Jumlah Tiket : " + jumlah);
        System.out.println("Total Bayar  : Rp " + total);
        System.out.println("==============================");
    }
}
