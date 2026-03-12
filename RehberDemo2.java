import java.util.Scanner;
public class RehberDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rehber rehber = new Rehber();
		int tercih = 0;
		Scanner keyboard = new Scanner(System.in);

		while (true) {
            menuGoruntule();

            while (!keyboard.hasNextInt()) {
                System.out.print("Lütfen geçerli bir sayı girin: ");
                keyboard.next(); // invalid input discard
            }

            tercih = keyboard.nextInt();
            keyboard.nextLine(); // clear newline

            switch (tercih) {
                case 1:
                    System.out.print("Ad: ");
                    String ad = keyboard.nextLine();
                    System.out.print("Soyad: ");
                    String soyAd = keyboard.nextLine();
                    System.out.print("Telefon No: ");
                    String telNo = keyboard.nextLine();
                    rehber.kayitEkle(ad, soyAd, telNo);
                    break;

                case 2:
                    System.out.print("Aranan Ad: ");
                    String arananAd = keyboard.nextLine();
                    System.out.print("Aranan Soyad: ");
                    String arananSoyad = keyboard.nextLine();
                    rehber.kayitBul(arananAd, arananSoyad);
                    break;

                case 3:
                    System.out.print("Silinecek Telefon No: ");
                    String silinecekNo = keyboard.nextLine();
                    rehber.kayitSil(silinecekNo);
                    break;

                case 4:
                    rehber.kayitlariGoruntule();
                    break;

                case 5:
                    System.out.println("Program Sonlandırıldı!");
                    keyboard.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lütfen geçerli bir seçenek girin.");
            }
        }
		
	}
	
	public static void menuGoruntule() {
		System.out.println("\n Telefon rehberi seçenekleri:");
		System.out.println("1) Kayıt Ekle");
		System.out.println("2) Kayıt Bul");
		System.out.println("3) Kayıt Sil");
		System.out.println("4) Tüm Kayıtları Görüntüle");
		System.out.println("5) Çıkış");
		
		System.out.print("Tercihinizi giriniz: ");
	} 
}
