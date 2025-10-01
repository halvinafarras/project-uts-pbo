package Transaksi;

import Model.*;

public class Transaksi {
    private Pembeli pembeli;
    private TiketBioskop tiket;
    private int jumlah;

    public Transaksi(Pembeli pembeli, TiketBioskop tiket, int jumlah) {
        this.pembeli = pembeli;
        this.tiket = tiket;
        this.jumlah = jumlah;
    }

    public Pembayaran prosesPembayaran() {
        double total = tiket.getHarga() * jumlah;
        return new Pembayaran(total);
    }

    public Pembeli getPembeli() {
        return pembeli;
    }

    public TiketBioskop getTiket() {
        return tiket;
    }

    public int getJumlah() {
        return jumlah;
    }
}
