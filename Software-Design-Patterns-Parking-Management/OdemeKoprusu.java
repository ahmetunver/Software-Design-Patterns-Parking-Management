// Bridge Deseni ile Ödeme Köprüsü
interface OdemeIslemi {
    void odemeYap(double miktar);
}

class OdemeKoprusu implements OdemeIslemi {
    private OdemeStratejisi odemeStratejisi;

    public OdemeKoprusu(OdemeStratejisi odemeStratejisi) {
        this.odemeStratejisi = odemeStratejisi;
    }

    @Override
    public void odemeYap(double miktar) {
        odemeStratejisi.odemeYap(miktar);
    }
}