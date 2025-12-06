//DATA LAYER
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UrunDeposu {

    private Map<String, List<Urun>> kategoriler = new HashMap<>();

    public UrunDeposu() {
        //Yiyecekler
        ekle(new Yiyecekler(550, "Pizza"));
        ekle(new Yiyecekler(450, "Hamburger"));
        ekle(new Yiyecekler(180, "Tavuk Pilav"));
        //İçecekler
        ekle(new Icecekler(100, "Kola"));
        ekle(new Icecekler(60, "Ayran"));
        ekle(new Icecekler(95, "Limonata"));
    }

    private void ekle(Urun urun) {
        String kat = urun.getKategori();
        if (!kategoriler.containsKey(kat)) {
            kategoriler.put(kat, new ArrayList<>());
        }
        kategoriler.get(kat).add(urun);
    }

    public void kategoriyiListele(String kategori) {
        List<Urun> liste = kategoriler.getOrDefault(kategori, new ArrayList<>());
        if (liste.isEmpty()) {
            System.out.println("Ürün bulunamadı.");
            return;
        }
        System.out.println("\n--- " + kategori.toUpperCase() + " ---");
        final int[] sayac = {1};

        liste.forEach(urun -> {
            System.out.println(sayac[0] + ". " + urun.bilgiGoster());
            sayac[0]++;
        });
    }

    public Urun getUrun(String kategori, int index) {
        List<Urun> liste = kategoriler.getOrDefault(kategori, new ArrayList<>());
        if (index >= 0 && index < liste.size()) {
            return liste.get(index);
        }
        return null;
    }
}
