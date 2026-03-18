import java.util.*;

// Ürün sınıfı
class Arac {
    private String model;
    private String tip;
    private String marka;
    private double fiyat;

    public Arac(String model, String tip, String marka, double fiyat) {
        this.model = model;
        this.tip = tip;
        this.marka = marka;
        this.fiyat = fiyat;
    }

    public String getModel() {
        return model;
    }

    public String getTip() {
        return tip;
    }

    public String getMarka() {
        return marka;
    }

    public double getFiyat() {
        return fiyat;
    }
}