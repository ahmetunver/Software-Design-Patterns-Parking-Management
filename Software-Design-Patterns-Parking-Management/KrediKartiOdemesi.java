// Decorator Deseni ile Ödeme İşlemi
interface Odeme {
    void odemeYap(double miktar);
}

class KrediKartiOdemesi implements Odeme {
    @Override
    public void odemeYap(double miktar) {
        // Kredi kartı ile ödeme işlemleri burada yapılır.
        System.out.println(miktar + " TL kredi kartı ile ödendi.");
    }
}

class GuvenliOdemeDecorator implements Odeme {
    private Odeme odeme;

    public GuvenliOdemeDecorator(Odeme odeme) {
        this.odeme = odeme;
    }

    @Override
    public void odemeYap(double miktar) {
        // Güvenlik kontrolleri burada yapılır.
        System.out.println("Güvenlik kontrolleri yapılıyor...");
        odeme.odemeYap(miktar);
    }
}