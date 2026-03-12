
public class Rehber {

	private Kayit[] telRehber = new Kayit[100];
	public int kayitSayisi = 0;
	
	public void kayitEkle(String ad, String soyAd, String telNo) {
		if (kayitSayisi < telRehber.length) {
			telRehber[kayitSayisi++] = new Kayit(ad, soyAd, telNo);
		}
		else {
			System.out.println("Rehber dolu, yeni kişi eklenemiyor");
		}
	}
	
	public void kayitBul(String ad, String soyAd) {
		boolean bulundu = false;
		for (int i = 0; i < kayitSayisi; i++) {
			Kayit kisi = telRehber[i];
			if ((ad.equalsIgnoreCase(kisi.getAd())) && (soyAd.equalsIgnoreCase(kisi.getSoyAd()))) {
				System.out.println("Kişi Bulundu!");
				System.out.println("Ad: " + kisi.getAd());
	            System.out.println("Soyad: " + kisi.getSoyAd());
				System.out.println("Telefon No: " + kisi.getTelNo());
				bulundu = true;
				break;
			}
			if(!bulundu) {
				System.out.println("Kişi Bulunamadı!");
			}}
	}
	
	public void kayitSil(String telNo) {
		boolean silindi = false;
        for (int i = 0; i < kayitSayisi; i++) {
            if (telRehber[i].getTelNo().equalsIgnoreCase(telNo)) {
                for (int j = i; j < kayitSayisi - 1; j++) {
                    telRehber[j] = telRehber[j + 1];
                }
                telRehber[kayitSayisi - 1] = null; 
                System.out.println(telNo + " numaralı kayıt silindi.");
                silindi = true;
                break;
                }
        }
        if(!silindi) {
        System.out.println(telNo + " numaralı kayıt bulunamadı.");
        }
        }
		
	public void kayitlariGoruntule() {
		if(kayitSayisi == 0) {
			System.out.println("Rehberde kayıt bulunmamaktadır!");
			return;
		}
		
/*		for (int i = 0; i < kayitSayisi; i++) {
			Kayit kisi = telRehber[i];
			System.out.println("Ad: " + kisi.getAd());
			System.out.println("Soyad: " + kisi.getSoyAd());
			System.out.println("Telefon No: " + kisi.getTelNo());
			System.out.println(" ");
		}
	}
} */
		
		System.out.println("Rehberdeki Kayıtlar:");
	    System.out.println("---------------------");
	    int gorunenSira = 1;
	    for (int i = 0; i < telRehber.length; i++) {
	        Kayit kisi = telRehber[i];
	        if (kisi == null) continue; // null kayıtları atla

	        System.out.printf("%d. Kayıt\n", gorunenSira++);
	        System.out.println("Ad         : " + kisi.getAd());
	        System.out.println("Soyad      : " + kisi.getSoyAd());
	        System.out.println("Telefon No : " + kisi.getTelNo());
	        System.out.println("---------------------");
	    }}}

