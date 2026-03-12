import java.util.Scanner;

public class RehberDemo {

    public static void main(String[] args) {
        Rehber rehber = new Rehber();
        int tercih = 0;
        Scanner keyboard = new Scanner(System.in);

        while (true) {
            menuGoruntule();

            if (keyboard.hasNextInt()) {
                tercih = keyboard.nextInt();
                keyboard.nextLine(); 

                if (tercih == 1) {
                    System.out.print("Ad: ");
                    String ad = keyboard.nextLine();
                    System.out.print("Soyad: ");
                    String soyAd = keyboard.nextLine();
                    System.out.print("Telefon No: ");
                    String telNo = keyboard.nextLine();
                    rehber.kayitEkle(ad, soyAd, telNo);

                } else if (tercih == 2) {
                    System.out.print("Aranan Ad: ");
                    String arananAd = keyboard.nextLine();
                    System.out.print("Aranan Soyad: ");
                    String arananSoyad = keyboard.nextLine();
                    rehber.kayitBul(arananAd, arananSoyad);

                } else if (tercih == 3) {
                    System.out.print("Silinecek Telefon No: ");
                    String silinecekNo = keyboard.nextLine();
                    rehber.kayitSil(silinecekNo);

                } else if (tercih == 4) {
                    rehber.kayitlariGoruntule();

                } else if (tercih == 5) {
                    System.out.println("Programdan çıkılıyor...");
                    keyboard.close();
                    break;

                } else {
                    System.out.println("Geçersiz seçim! Lütfen 1-5 arasında bir sayı giriniz.");
                }
            } else {
                System.out.println("Lütfen geçerli bir sayı giriniz!");
                keyboard.nextLine(); // hatalı girişi temizle
            }
        }
    }

    public static void menuGoruntule() {
        System.out.println("\nTelefon Rehberi Seçenekleri:");
        System.out.println("1) Kayıt Ekle");
        System.out.println("2) Kayıt Bul");
        System.out.println("3) Kayıt Sil");
        System.out.println("4) Tüm Kayıtları Görüntüle");
        System.out.println("5) Çıkış");
        System.out.print("Tercihinizi giriniz: ");
    }
}