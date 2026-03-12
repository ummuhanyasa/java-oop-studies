
public class PersonelOtomasyonu {

	public String Ad;
	public String SoyAd;
	public int TCKN;
	public String EğitimDurumu;
	public String DoğumYeri;
	public String DoğumTarihi;
	public String Unvan;
	public int PersonelNO;
	
	public String getAd()
	{
		return Ad;
	}
	public void setAd(String YeniAd)
	{
		Ad = YeniAd;
	}
	
	public String getSoyAd()
	{
		return SoyAd;
	}
	public void setSoyAd(String YeniSoyAd)
	{
		SoyAd =YeniSoyAd;
	}
	
	public int getTCKN()
	{
		return TCKN;
	}
	public void setTCKN(int YeniTCKN)
	{
		TCKN = YeniTCKN;
	}
	
	public String getEğitimDurumu()
	{
		return EğitimDurumu;
	}
	public void setEğitimDurumu(String YeniEğitimDurumu)
	{
		EğitimDurumu = YeniEğitimDurumu;
	}
	
	public String getDoğumYeri()
	{
		return DoğumYeri;
	}
	public void setDoğumYeri(String YeniDoğumYeri)
	{
		DoğumYeri = YeniDoğumYeri;
	}
	
	public String getDoğumTarihi()
	{
		return DoğumTarihi;
	}
	public void setDoğumTarihi(String YeniDoğumTarihi)
	{
		DoğumTarihi = YeniDoğumTarihi;
	}
	
	public String getUnvan()
	{
		return Unvan;
	}
	public void setUnvan(String YeniUnvan)
	{
		Unvan = YeniUnvan;
	}
	
	public int getPersonelNO()
	{
		return PersonelNO;
	}
	public void setPersonelNO(int YeniPersonelNO)
	{
		PersonelNO = YeniPersonelNO;
	}
	
	public PersonelOtomasyonu()
	{
		Ad = "";
		SoyAd = "";
		TCKN = 0;
	 	EğitimDurumu = "";
	 	DoğumYeri = "";
	 	DoğumTarihi = "";
	 	Unvan = "";
	 	PersonelNO = 0;
	}
	
	public PersonelOtomasyonu(int PersonelNo)
	{
		Ad = "";
		SoyAd = "";
		TCKN = 0;
	 	EğitimDurumu = "";
	 	DoğumYeri = "";
	 	DoğumTarihi = "";
	 	Unvan = "";
		PersonelNO = PersonelNo;
	}
	
	public void PersonelOtomasonu(String AD, String SoyAD, int TCKNo, int PersonelNo) //Bu satır niye void olmayınca hata 
	{																				  //veriyor? Lab dersinde niye vermedi?		
		Ad = AD;
		SoyAd = SoyAD;
		TCKN = TCKNo;
		EğitimDurumu = "";
	 	DoğumYeri = "";
	 	DoğumTarihi = "";
	 	Unvan = "";
		PersonelNO = PersonelNo;
	}
	
	public void PersonelListesi()
	{
		 System.out.println("Personel:");
		
		 System.out.println("Ad: " + getAd());
		 System.out.println("Soyad: " + getSoyAd());
		 System.out.println("TC Kimlik No: " + getTCKN());
		 System.out.println("Personel No: " + getPersonelNO());
		 System.out.println("Eğitim Durumu: " + getEğitimDurumu());
		 System.out.println("Unvan: " + getUnvan());
		 System.out.println("Doğum Tarihi: " + getDoğumTarihi());
		 System.out.println("Doğum Yeri: " + getDoğumYeri());
	}
}

