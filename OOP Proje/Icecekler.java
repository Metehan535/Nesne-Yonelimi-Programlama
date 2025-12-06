//MODEL LAYER
public class Icecekler extends Urun {
    public Icecekler(double fiyat, String isim) {
        super("İçecekler", fiyat, isim);
    }

    @Override
    public String bilgiGoster() {
        return "[İçecek] " + getIsim() + " - " + getFiyat() + " TL";
    }
}
