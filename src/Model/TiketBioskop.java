package Model;

public class TiketBioskop extends Tiket {
    private DataFilm film;

    public TiketBioskop(String jenis, double harga, DataFilm film) {
        super(jenis, harga);
        this.film = film;
    }

    public DataFilm getFilm() {
        return film;
    }

    @Override
    public String getInfoTiket() {
        return "Tiket " + jenis + " untuk film '" + film.getJudul() + "' seharga Rp " + harga;
    }
}
