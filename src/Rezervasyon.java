public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException;
        }
        if (oda == null) {
            throw new IllegalArgumentException;
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException;
        }

        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double toplamUcret() {
        double tutar = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            tutar = tutar * 0.90;
        }
        return tutar;
    }

    public void ozetYazdir() {
        System.out.println("Misafir: " + misafir.tamAd() + " | Oda No: " + oda.getOdaNumarasi() + " | Gece: " + geceSayisi + " | Toplam Ucret: " + toplamUcret() + " TL");
    }
}
