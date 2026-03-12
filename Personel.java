
public class Personel {

	public static void main(String[] args) {
		PersonelOtomasyonu Personel1 = new PersonelOtomasyonu();
		Personel1.Ad = "Elif";
		Personel1.SoyAd = "Demir";
		Personel1.TCKN = 1111111111;
		Personel1.EğitimDurumu = "Yüksek Lisans";
		Personel1.DoğumYeri = "Ankara";
		Personel1.DoğumTarihi = "03.01.1995";
		Personel1.Unvan = "Bilgisayar Mühendisi";
		Personel1.PersonelNO = 0001;
		
		PersonelOtomasyonu Personel2 = new PersonelOtomasyonu();
		Personel2.Ad = "Mehmet";
		Personel2.SoyAd = "Yılmaz";
		Personel2.TCKN = 222222222;
		Personel2.EğitimDurumu = "Lisans";
		Personel2.DoğumYeri = "İzmir";
		Personel2.DoğumTarihi = "15.06.1998";
		Personel2.Unvan = "Yazılım Geliştirici";
		Personel2.PersonelNO = 0002;
		
		PersonelOtomasyonu Personel3 = new PersonelOtomasyonu();
		Personel3.Ad = "Zeynep";
		Personel3.SoyAd = "Kaya";
		Personel3.TCKN = 333333333;
		Personel3.EğitimDurumu = "Lisans";
		Personel3.DoğumYeri = "Bursa";
		Personel3.DoğumTarihi = "22.09.2000";
		Personel3.Unvan = "Sistem Analisti";
		Personel3.PersonelNO = 0003;
		
		PersonelOtomasyonu Personel4 = new PersonelOtomasyonu();
		Personel4.Ad = "Burak";
		Personel4.SoyAd = "Çelik";
		Personel4.TCKN = 444444444;
		Personel4.EğitimDurumu = "Önlisans";
		Personel4.DoğumYeri = "Trabzon";
		Personel4.DoğumTarihi = "08.03.1997";
		Personel4.Unvan = "Ağ Yöneticisi";
		Personel4.PersonelNO = 0004;
		
		Personel1.PersonelListesi();
		System.out.println(" ");
		Personel2.PersonelListesi();
		System.out.println(" ");
		Personel3.PersonelListesi();
		System.out.println(" ");
		Personel4.PersonelListesi();
		System.out.println(" ");
	}
}
