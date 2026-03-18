import java.util.*;
// Iterator Deseni ile Araç Listesi
interface AracIterator {
    boolean hasNext();
    Arac next();
}

class AracListesi implements AracIterator {
    private List<Arac> araclar;
    private int konum;

    public AracListesi(List<Arac> araclar) {
        this.araclar = araclar;
        this.konum = 0;
    }

    @Override
    public boolean hasNext() {
        return konum < araclar.size();
    }

    @Override
    public Arac next() {
        if (hasNext()) {
            return araclar.get(konum++);
        }
        return null;
    }
}