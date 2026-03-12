import java.util.Scanner;
public class CepTelefonu extends Urun{
	private int ekranYenilemeHizi;
	private int bellekKapasitesi;
	private int kameraCozunurluk;
	
	public void setEkranYenilemeHızı(int ekranYenilemeHizi) {
		this.ekranYenilemeHizi = ekranYenilemeHizi;
	}
	
	public void setBellekKapasitesi (int bellekKapasitesi) {
		this.bellekKapasitesi = bellekKapasitesi;
	}
	
	public void setKameraCozunurluk (int kameraCozunurluk) {
		this.kameraCozunurluk = kameraCozunurluk;
	}
	
	public int getEkranYenilemeHızı() {
		return ekranYenilemeHizi;
	}
	
	public int getBellekKapasitesi() {
		return bellekKapasitesi;
	}
	
	public int getKameraCozunurluk() {
		return kameraCozunurluk;
	}
	
	public Object urunGir(Object urun) {
		Scanner keyboard = new Scanner(System.in);
		CepTelefonu ct = new CepTelefonu();
		System.out.println("Ürün Türü: ");
		ct.setTur(keyboard.nextLine());
		System.out.println("Marka: ");
		ct.setMarka(keyboard.nextLine());
		System.out.println("Fiyat: ");
		ct.setFiyat(keyboard.nextDouble());
		System.out.println("Adet: ");
		ct.setAdet(keyboard.nextInt());
		System.out.println("Ekran Yenileme Hızı: ");
		ct.setEkranYenilemeHızı(keyboard.nextInt());
		System.out.println("Bellek Kapasitesi: ");
		ct.setBellekKapasitesi(keyboard.nextInt());
		System.out.println("Kamera Çözünürlüğü: ");
		ct.setKameraCozunurluk(keyboard.nextInt());
		
		return urun;
	}
	
	public Object urunSorgula(Object urun) {
		CepTelefonu cT = (CepTelefonu) urun;
		System.out.println("Ürün Türü: Cep Telefonu");
		System.out.println("Marka: " + getMarka());
		System.out.println("Fiyat: " + getFiyat());
		System.out.println("Adet: " + getAdet());
		System.out.println("Ekran Yenileme Hızı: " + getEkranYenilemeHızı());
		System.out.println("Bellek Kapasitesi: " + getBellekKapasitesi());
		System.out.println("Kamera Çözünürlüğü: " + getKameraCozunurluk());
		
		return urun;
	}
}
