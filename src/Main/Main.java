package Main;

import java.util.Scanner;
import Model.*;
import Transaksi.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("\n=== Welcome to Yasiie XXI ===");
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Umur: ");
        int umur = input.nextInt();
        input.nextLine(); // clear buffer

        Pembeli pembeli = new Pembeli(nama, umur);

        System.out.println("\n=== Daftar Film ===");
        DataFilm[] daftarFilm = {
            new DataFilm("Sore Istri Dari Masa Depan"),
            new DataFilm("Spiderman No Way Home"),
            new DataFilm("The Conjuring Last Rites Possession")
        };

        for (int i = 0; i < daftarFilm.length; i++) {
            System.out.println((i + 1) + ". " + daftarFilm[i].getJudul());
        }

        System.out.print("Pilih film (1-3): ");
        int pilihFilm = input.nextInt();
        DataFilm filmDipilih = daftarFilm[pilihFilm - 1];

        System.out.println("\n=== Jenis Tiket ===");
        System.out.println("1. Reguler (Rp 40.000)");
        System.out.println("2. VIP (Rp 75.000)");
        System.out.print("Pilih jenis tiket (1-2): ");
        int pilihJenis = input.nextInt();

        String jenisTiket;
        double hargaTiket;
        if (pilihJenis == 1) {
            jenisTiket = "Reguler";
            hargaTiket = 40000;
        } else {
            jenisTiket = "VIP";
            hargaTiket = 75000;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        TiketBioskop tiket = new TiketBioskop(jenisTiket, hargaTiket, filmDipilih);
        Transaksi transaksi = new Transaksi(pembeli, tiket, jumlah);

        Pembayaran pembayaran = transaksi.prosesPembayaran();
        pembayaran.cetakStruk(pembeli.getNama(), pembeli.getUmur(),
                tiket.getFilm().getJudul(), tiket.getJenis(), jumlah);

        System.out.println("\nInfo Tiket: " + tiket.getInfoTiket());

        input.close();
    }
}
