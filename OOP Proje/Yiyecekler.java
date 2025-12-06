//MODEL LAYER
public class Yiyecekler extends Urun {
    public Yiyecekler(double fiyat, String isim) {
        super("Yiyecekler", fiyat, isim);
    }

    @Override
    public String bilgiGoster() {
        return "[Yiyecek] " + getIsim() + " - " + getFiyat() + " TL";
    }
}
