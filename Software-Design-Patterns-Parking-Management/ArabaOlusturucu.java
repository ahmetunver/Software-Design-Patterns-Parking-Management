// Builder Deseni ile Araç Oluşturucu
interface AracOlusturucu {
    void setModel(String model);
    void setTip(String tip);
    void setMarka(String marka);
    void setFiyat(double fiyat);
    Arac getResult();
}

class ArabaOlusturucu implements AracOlusturucu {
    private String model;
    private String tip;
    private String marka;
    private double fiyat;

    @Override
    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public void setTip(String tip) {
        this.tip = tip;
    }

    @Override
    public void setMarka(String marka) {
        this.marka = marka;
    }

    @Override
    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }

    @Override
    public Arac getResult() {
        return new Arac(model, tip, marka, fiyat);
    }
}