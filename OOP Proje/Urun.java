//MODEL LAYER
public class Urun implements IUrun {
    private String isim;
    private double fiyat;
    private String kategori;

    public Urun(String kategori, double fiyat, String isim) {
        this.kategori = kategori;
        this.fiyat = fiyat;
        this.isim = isim;
    }

    public String getIsim() {
        return isim;
    }

    public String getKategori() {
        return kategori;
    }

    @Override
    public double getFiyat() {
        return fiyat;
    }

    @Override
    public String bilgiGoster() {
        return isim + " - " + fiyat + " TL";
    }
}
