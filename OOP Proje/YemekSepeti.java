//UI LAYER
import java.util.Scanner;

public class YemekSepeti {
    private static UrunDeposu depo = new UrunDeposu();
    private static Sepet<Urun> sepet = new Sepet<>();
    private static double bakiye = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("YEMEK SEPETİ");
        System.out.print("Kullanıcı adı: ");
        String user = scanner.nextLine();
        System.out.print("Şifre: ");
        String pass = scanner.nextLine();

        if (user.equals("admin") && pass.equals("admin")) {
            System.out.println("Yemek Sepetine Hoş geldiniz!\n");
            anaMenu();
        } else {
            System.out.println("Hatalı giriş lütfen tekrar deneyiniz.");
        }
    }

    public static void anaMenu() {
        while (true) {
            System.out.println("1.Kategoriler 2.Sepetim 3.Bakiyem 4.Bakiye Yükle 5.Ödeme 0.Çıkış");
            System.out.print("Seçim: ");
            int sec = scanner.nextInt();

            switch (sec) {
                case 1: kategoriMenu(); break;
                case 2: sepet.listele(); break;
                case 3: System.out.println("Bakiye: " + bakiye + " TL"); break;
                case 4: bakiyeYukle(); break;
                case 5: odemeYap(); break;
                case 0: System.out.println("Çıkış Yapılıyor..."); return;
                default: System.out.println("Geçersiz İşlem Lütfen Tekrar Deneyiniz.");
            }
        }
    }

    public static void kategoriMenu() {
        System.out.println("\n1.Yiyecekler 2.İçecekler 0.Geri");
        System.out.print("Seçim: ");
        int sec = scanner.nextInt();

        String kategori = "";
        if (sec == 1) kategori = "Yiyecekler";
        else if (sec == 2) kategori = "İçecekler";
        else return;

        depo.kategoriyiListele(kategori);

        System.out.print("Sepete ekle (0=Geri): ");
        int urunNo = scanner.nextInt();
        if (urunNo > 0) {
            Urun urun = depo.getUrun(kategori, urunNo - 1);
            if (urun != null) sepet.ekle(urun);
            else System.out.println("Geçersiz!");
        }
    }

    public static void bakiyeYukle() {
        System.out.print("Miktar: ");
        double miktar = scanner.nextDouble();
        if (miktar > 0) {
            bakiye += miktar;
            System.out.println("Yeni bakiye: " + bakiye + " TL");
        }
    }

    public static void odemeYap() {
        if (sepet.bosMu()) {
            System.out.println("Sepet boş!");
            return;
        }
        sepet.listele();
        double toplam = sepet.toplamTutar();

        System.out.print("Onayla (1=Evet): ");
        if (scanner.nextInt() == 1) {
            if (bakiye >= toplam) {
                bakiye -= toplam;
                System.out.println("Ödeme Başarılı Afiyet Olsun! Kalan: " + bakiye + " TL");
                sepet.temizle();
            } else {
                System.out.println("Yetersiz bakiye! Gereken: " + toplam + " TL");
            }
        }
    }
}
