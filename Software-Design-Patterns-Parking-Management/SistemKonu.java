import java.util.*;
class SistemKonu {
    private List<Gozlemci> gozlemciler = new ArrayList<>();

    public void gozlemciEkle(Gozlemci gozlemci) {
        gozlemciler.add(gozlemci);
    }

    public void gozlemcilereBildir(String mesaj) {
        for (Gozlemci gozlemci : gozlemciler) {
            gozlemci.guncelle(mesaj);
        }
    }
}