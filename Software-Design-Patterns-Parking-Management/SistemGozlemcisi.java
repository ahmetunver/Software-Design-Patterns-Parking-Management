// Observer Deseni ile Sistem Bildirimleri
interface Gozlemci {
    void guncelle(String mesaj);
}

class SistemGozlemcisi implements Gozlemci {
    @Override
    public void guncelle(String mesaj) {
        // Sistem bildirimlerini işle
        System.out.println("\nSistem Gözlemcisi: " + mesaj);
    }
}