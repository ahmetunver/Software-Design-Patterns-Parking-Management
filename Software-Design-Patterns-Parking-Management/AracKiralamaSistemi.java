import java.util.*;


// Ana sınıf
public class AracKiralamaSistemi {
    public static void main(String[] args) {
        // Örnek kullanım
        List<Arac> araclar = new ArrayList<>();
        araclar.add(new Arac("Passat", "Sedan", "Volkswagen", 350.0));
        araclar.add(new Arac("A2", "Sedan", "Anadol", 200.0));
        araclar.add(new Arac("Golf", "Hatchback", "Volkswagen", 270.0));
        araclar.add(new Arac("Focus", "Hatchback", "Ford", 280.0));
        araclar.add(new Arac("Megane1", "Cabrio", "Renault", 280.0));
        araclar.add(new Arac("CLK63", "Cabrio", "Mercedes", 280.0));
        araclar.add(new Arac("Challenger", "Sedan", "Dodge", 280.0));
        araclar.add(new Arac("RS6", "StationWagon", "Audi", 550.0));
        araclar.add(new Arac("A4 Cabrio", "Cabrio", "Audi", 400.0));
        System.out.println("Mevcut araçlar ve fiyatları:\n");
        for (Arac arac : araclar) {
            System.out.println("Model: " + arac.getModel() + ", Tip: " + arac.getTip() + ", Marka: " + arac.getMarka() + ", Fiyat: " + arac.getFiyat() + " TL");
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nLütfen araç tipini seçiniz: Sedan, Hatchback, StationWagon, Cabrio");
        String secim = scanner.nextLine();

        System.out.println("Seçtiğiniz tip: " + secim);
        System.out.println("\nMevcut araçlar:");

        for (Arac arac : araclar) {
            if (arac.getTip().equalsIgnoreCase(secim)) {
                System.out.println("Model: " + arac.getModel() + ", Marka: " + arac.getMarka() + ", Fiyat: " + arac.getFiyat() + " TL");
            }
        }
        System.out.println("\nLütfen aracın markasını giriniz:");
        String marka = scanner.nextLine();
        System.out.println("\nLütfen aracın modelini giriniz:");
        String model = scanner.nextLine();

        Arac secilenArac = null;
        for (Arac arac : araclar) {
            if (arac.getTip().equalsIgnoreCase(secim) && arac.getMarka().equalsIgnoreCase(marka) && arac.getModel().equalsIgnoreCase(model)) {
                secilenArac = arac;
                break;
            }
        }

        if (secilenArac != null) {
            System.out.println("\nSeçilen araç: " + secilenArac.getMarka() + " " + secilenArac.getModel() + ", Fiyat: " + secilenArac.getFiyat() + " TL");
        } else {
            System.out.println("Belirtilen özelliklere uygun araç bulunamadı.");
        }

        System.out.println("Araç rezervasyonu yapmak istiyor musunuz? (E/H)");
        String cevap = scanner.nextLine();
        if (cevap.equalsIgnoreCase("E")) {
            System.out.println("Telefon numaranızı giriniz:");
            String telefon = scanner.nextLine();
            KimlikDogrulamaProxy kimlikDogrulamaProxy = new KimlikDogrulamaProxy();
            boolean kimlikDogrulandi = kimlikDogrulamaProxy.kimlikDogrula(telefon);
            if (kimlikDogrulandi) {
                System.out.println("Rezervasyon yapıldı!");
            } else {
                System.out.println("Kimlik doğrulanamadı, rezervasyon yapılamadı!");
            }
        } else {
            System.out.println("\nRezervasyon yapılmadı!");



        OdemeStratejisi odemeStratejisi = new KrediKartiStratejisi();
        OdemeIslemi odemeIslemi = new OdemeKoprusu(odemeStratejisi);
        odemeIslemi.odemeYap(secilenArac.getFiyat());
        }

        SistemKonu sistemKonu = new SistemKonu();
        sistemKonu.gozlemciEkle(new SistemGozlemcisi());
        sistemKonu.gozlemcilereBildir("Sistem başlatıldı.");

        AracZiyareti aracZiyareti = new FiyatZiyareti();
        for (Arac arac : araclar) {
            aracZiyareti.ziyaretEt(arac);
        }
    }
}