// Visitor Deseni ile Araç Ziyareti
interface AracZiyareti {
    void ziyaretEt(Arac arac);
}

class FiyatZiyareti implements AracZiyareti {
    @Override
    public void ziyaretEt(Arac arac) {
        System.out.println(arac.getModel() + " model aracın fiyatı: " + arac.getFiyat() + " TL");
    }
}