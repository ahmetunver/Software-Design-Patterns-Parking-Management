// Strategy Deseni ile Ödeme Stratejileri
interface OdemeStratejisi {
    void odemeYap(double miktar);
}

class KrediKartiStratejisi implements OdemeStratejisi {
    @Override
    public void odemeYap(double miktar) {
        // Kredi kartı ile ödeme işlemleri burada yapılır.
        System.out.println(miktar + " TL kredi kartı ile ödendi.");
    }
}

class NakitStratejisi implements OdemeStratejisi {
    @Override
    public void odemeYap(double miktar) {
        // Nakit ödeme işlemleri burada yapılır.
        System.out.println(miktar + " TL nakit olarak ödendi.");
    }
}