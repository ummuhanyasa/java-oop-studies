import java.util.Scanner;
public class DemoUrun {
	public Urun [] urunListesi;
	public int girilenUrunSayısı;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CepTelefonu cepTelefonu = new CepTelefonu();
		FotoğrafMakinesi fotografMakinesi = new FotoğrafMakinesi();
		int menuNo = 0;
		int urunNo = 0;
        Scanner keyboard = new Scanner(System.in);
		boolean devam = true;
		
		while(devam) {
			baslikYazdır();
			System.out.println("Lütfen yapmak istediğiniz işlemi seçiniz!");
			menuYazdır();
			
			if (keyboard.hasNextInt()) {
                menuNo = keyboard.nextInt();
                keyboard.nextLine(); 
                
                if (menuNo == 1) {
                	System.out.println("Lütfen işlem yapmak istediğiniz ürünü seçiniz!");
        			menuUrunSeç();
        			if (urunNo == 1) {
        				cepTelefonu.urunGir(keyboard);
        			}
        			else if (urunNo == 2) {
        				fotografMakinesi.urunGir(keyboard);
        			}
        		}
                
                else if (menuNo == 2) {
                	System.out.println("Lütfen işlem yapmak istediğiniz ürünü seçiniz!");
        			menuUrunSeç();
        			if (urunNo == 1) {
        				cepTelefonu.urunSorgula(keyboard);
        			}
        			else if (urunNo == 2) {
        				fotografMakinesi.urunSorgula(keyboard);
        			}
                }
                
                else if (menuNo == 3) {
                	
                }
	}

	public static void baslikYazdır() {
		System.out.println("*********************************************");
		System.out.println("*** STOK ÜRÜN GİRİŞ VE SORGULAMA PROGRAMI ***");
		System.out.println("*********************************************public s");
	}
	
	public static void menuYazdır() {
		System.out.println("\nMENU");
		System.out.println("(1) Ürün gir");
		System.out.println("(2) Ürün sorgula");
		System.out.println("(3) Ürün listesi sıfırla"); //Belirli bir ürünü silmek için bir şeyler eklenebilir 
		System.out.println("(4) Programı sonlandır\n");
	}
	
	public static void menuUrunSeç() {
		System.out.println("\t(1) Cep Telefonu");
		System.out.println("\t(2) Fotoğraf Makinesi\n");
	}
	
	public void urunListesiSıfırla() {
			
		}
	}
}
