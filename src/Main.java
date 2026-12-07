public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Ad Soyad | Öğrenci No");

        Oda oda101 = new Oda(101, "Tek", 1, 1500.0);
        Oda oda204 = new Oda(204, "Çift", 2, 2400.0);
        Oda oda305 = new Oda(305, "Aile", 4, 3800.0);

        oda101.bilgiYazdir();
        oda204.bilgiYazdir();
        oda305.bilgiYazdir();

        Misafir misafir1 = new Misafir("Ahmet", "Kaya", "05321112233");
        Misafir misafir2 = new Misafir("Zeynep", "Demir", "5554443322");

        Rezervasyon rez1 = new Rezervasyon(misafir1, oda204, 2, 3);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda204, 2, 8);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda305, 3, 2);

        System.out.println("--- Rezervasyon Ozetleri ---");
        rez1.ozetYazdir();
        rez2.ozetYazdir();
        rez3.ozetYazdir();

        System.out.println("--- Ortak Oda (204) Fiyat Degisimi Oncesi ---");
        System.out.println("Rez 1 Toplam Ucret: " + rez1.toplamUcret());
        System.out.println("Rez 2 Toplam Ucret: " + rez2.toplamUcret());

        oda204.fiyatGuncelle(20);

        System.out.println("--- Ortak Oda (204) Fiyat Degisimi Sonrasi (%20 Artis) ---");
        System.out.println("Rez 1 Toplam Ucret: " + rez1.toplamUcret());
        System.out.println("Rez 2 Toplam Ucret: " + rez2.toplamUcret());

        // Rapor icin hatali deneme satirlari (tek tek acip ciktiyi aldiktan sonra tekrar yorum satirina al):
        // Misafir hataliMisafir = new Misafir("Ali", "Yilmaz", "123456789012");
        // Rezervasyon hataliRez = new Rezervasyon(misafir1, oda101, 3, 2);
    }
}
