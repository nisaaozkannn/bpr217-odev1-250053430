class Oda {
    private final int odaNumarasi;
    private String odaTipi;
    private int kapasite;
    private double geceFiyati;

    public Oda(int odaNumarasi, String odaTipi, int kapasite, double geceFiyati) {
        if (odaNumarasi < 100 || odaNumarasi > 999) {
            throw new IllegalArgumentException;
        }
        if (odaTipi == null || (!odaTipi.equals("Tek") && !odaTipi.equals("Çift") && !odaTipi.equals("Aile"))) {
            throw new IllegalArgumentException;
        }
        if (kapasite < 1 || kapasite > 6) {
            throw new IllegalArgumentException;
        }
        if (geceFiyati <= 0) {
            throw new IllegalArgumentException;
        }

        this.odaNumarasi = odaNumarasi;
        this.odaTipi = odaTipi;
        this.kapasite = kapasite;
        this.geceFiyati = geceFiyati;
    }

    public int getOdaNumarasi() {
        return odaNumarasi;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public int getKapasite() {
        return kapasite;
    }

    public double getGeceFiyati() {
        return geceFiyati;
    }

    public void fiyatGuncelle(double yuzde) {
        double yeniFiyat = geceFiyati * (1 + yuzde / 100.0);
        if (yeniFiyat <= 0) {
            throw new IllegalArgumentException;
        }
        this.geceFiyati = yeniFiyat;
    }

    public void bilgiYazdir() {
        System.out.println("Oda No: " + odaNumarasi + " | Tip: " + odaTipi + " | Kapasite: " + kapasite + " | Gece Fiyati: " + geceFiyati + " TL");
    }
}
