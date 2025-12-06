//BUSINESS LAYER
import java.util.ArrayList;
import java.util.List;

public class Sepet<T extends Urun> {

    private List<T> urunler = new ArrayList<>();

    public void ekle(T urun) {
        urunler.add(urun);
        System.out.println(urun.getIsim() + " sepete eklendi.");
    }

    public void listele() {
        if (urunler.isEmpty()) {
            System.out.println("Sepet boş.");
            return;
        }
        System.out.println("\n--- SEPETİNİZ ---");
        for (int i = 0; i < urunler.size(); i++) {
            System.out.println((i + 1) + ". " + urunler.get(i).bilgiGoster());
        }
        System.out.println("Toplam: " + toplamTutar() + " TL\n");
    }

    public double toplamTutar() {
        return urunler.stream()
                .mapToDouble(urun -> urun.getFiyat())
                .sum();
    }

    public boolean bosMu() {
        return urunler.isEmpty();
    }

    public void temizle() {
        urunler.clear();
    }
}
