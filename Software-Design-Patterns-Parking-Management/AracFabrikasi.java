class AracFabrikasi {
    public static Arac aracOlustur(String tip, String model, String marka, double fiyat) {
        if (tip.equalsIgnoreCase("Sedan") || tip.equalsIgnoreCase("Hatchback") ||
                tip.equalsIgnoreCase("StationWagon") || tip.equalsIgnoreCase("Cabrio")) {
            AracOlusturucu olusturucu = new ArabaOlusturucu();
            olusturucu.setTip(tip);
            olusturucu.setModel(model);
            olusturucu.setMarka(marka);
            olusturucu.setFiyat(fiyat);
            return olusturucu.getResult();
        }
        return null;
    }
    }
