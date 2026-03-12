import java.util.Scanner;
public class FotoğrafMakinesi extends Urun {
	private int dijitalZoom;
	private int optikZoom;
	private FotoğrafMakinesi [] F_M = new FotoğrafMakinesi[100];
	private int urunSayisi = 0;
	
	public void setDijitalZoom(int dijitalZoom) {
		this.dijitalZoom = dijitalZoom;
	}
	
	public void setOptikZoom(int optikZoom) {
		this.optikZoom = optikZoom;
	}
	
	public int getDijitalZoom() {
		return dijitalZoom;
	}
	
	public int getOptikZoom() {
		return optikZoom;
	}
	
	public Object urunGir(Object urun) {
		Scanner keyboard = new Scanner(System.in);
		FotoğrafMakinesi fm = new FotoğrafMakinesi();
		System.out.println("Ürün Türü: ");
		fm.setTur(keyboard.nextLine());
		System.out.println("Marka: ");
		fm.setMarka(keyboard.nextLine());
		System.out.println("Fiyat: ");
		fm.setFiyat(keyboard.nextDouble());
		System.out.println("Adet: ");
		fm.setAdet(keyboard.nextInt());
		System.out.println("Dijital Zoom: ");
		fm.setDijitalZoom(keyboard.nextInt());
		System.out.println("Optik Zoom: ");
		fm.setOptikZoom(keyboard.nextInt());
		
		urunSayisi++;
		
		return fm;
	}
	
	public Object urunSorgula(Object urun) {
		FotoğrafMakinesi fM = (FotoğrafMakinesi) urun;
		System.out.println("Ürün Türü: Fotoğraf Makinesi");
		System.out.println("Marka: " + getMarka());
		System.out.println("Fiyat: " + getFiyat());
		System.out.println("Adet: " + getAdet());
		System.out.println("Dijital Zoom: " + getDijitalZoom());
		System.out.println("Optik Zoom: " + getOptikZoom());
		
		return null;
	}
	
}
