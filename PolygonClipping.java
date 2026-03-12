//Çokgen Kırpma (Polygon Clipping) Algoritması
/* 11x = a , 11y = b (İlk dikdörtgenin sol alt köşesi)
 * 12x = c , 12y = d (İlk dikdörtgenin sağ üst köşesi)
 * 21x = e , 21y = f (İkinci dikdörtgenin sol alt köşesi)
 * 22x = g , 22y = h (İkinci dikdörtgenin sağ üst köşesi)
 */
//Yazar Adı: Ümmühan YAŞA / Bilgisayar Mühendisi
//Değiştirilme tarihi: 06.03.2025


import java.util.Scanner;

public class PolygonClipping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String SagUst1, SolAlt1, SagUst2, SolAlt2;
		int a1, b1, b2, b3; //1: virgülün [","] indexini bulmak için
		int c1, d1, d2, d3; //2: parantezin [ ")"] yerini bulmak için
		int e1, f1, f2, f3; //3: virgülün indexini kaydırmak için 
		int g1, h1, h2, h3;
		int A, B, C, D, E, F, G, H; //String'lerin int'e çevirmek için
		int mx1, mx2, my1, my2; //Kenar uzunluklarını bulmak için 
		String a, b, c, d; //Birinci dikdörtgen için 
		String e, f, g, h; //İkinci dikdörtgen için 
		String k1, k2, k3, k4, k5, k6; //Kesişim noktaları için
		Scanner keyboard = new Scanner(System.in);
		System.out.print("İlk dikdörtgenin sol alt köşesinin koordinatlarını giriniz:");
		SolAlt1 = keyboard.nextLine();
		System.out.print("İlk dikdörtgenin sağ üst köşesinin koordinatlarını giriniz:");
		SagUst1 = keyboard.nextLine();
		System.out.print("İkinci dikdörtgenin sol alt köşesinin koordinatlarını giriniz:");
		SolAlt2 = keyboard.nextLine();
		System.out.print("İkinci dikdörtgenin sağ üst köşesinin koordinatlarını giriniz:");
		SagUst2 = keyboard.nextLine();
		
		// Virgülüln hangi indexte olduğunu bul indexOf metodu  
		// 1.index ile o index arasındaki karakterleri al substring metodu
{ //Bu kısım döngü ile yazılabilir mi ?		
	{	
		//SolAlt1'in x'i
		a1 = SolAlt1.indexOf(","); 
		//System.out.println(a1);
		a = SolAlt1.substring(1,a1);
		//System.out.println(a);
		
		//SolAlt1 'in y'si
		b1 = SolAlt1.indexOf(",");
		//System.out.println(b1);
		b2 = SolAlt1.indexOf(")");
		//System.out.println(b2);
		b3 = b1 + 1;
		b = SolAlt1.substring(b3,b2);
		//System.out.println(b);
	}	
		
	{
		//SagUst1'in x'i
		c1 = SagUst1.indexOf(",");
		//System.out.println(c1);
		c = SagUst1.substring(1,c1);
		//System.out.println(c);
		
		//SagUst1'in y'si
		d1 = SagUst1.indexOf(",");
		//System.out.println(d1);
		d2 = SagUst1.indexOf(")");
		//System.out.println(d2);
		d3 = d1 + 1;
		d = SagUst1.substring(d3,d2);
		//System.out.println(d);
	}
		
	{
		//SolAlt2'nin x'i
		e1 = SolAlt2.indexOf(",");
		//System.out.println(e1);
		e = SolAlt2.substring(1,e1);
		//System.out.println(e);
		
		//SolAlt2'nin y'si
		f1 = SolAlt2.indexOf(",");
		//System.out.println(f1);
		f2 = SolAlt2.indexOf(")");
		//System.out.println(f2);
		f3 = f1 + 1;
		f = SolAlt2.substring(f3,f2);
		//System.out.println(f);
	}
	
	{
		//SagUst2'nin x'i
		g1 = SagUst2.indexOf(",");
		//System.out.println(g1);
		g = SagUst2.substring(1,g1);
		//System.out.println(g);
		
		//SagUst2'nin y'si
		h1 = SagUst2.indexOf(",");
		//System.out.println(h1);
		h2 = SagUst2.indexOf(")");
		//System.out.println(h2);
		h3 = h1 + 1;
		h = SagUst2.substring(h3,h2);
		//System.out.println(h);
	}	
}		
		
		/* Integer.valueOf(String);
		 * Integer sınıfının bir Java yöntemidir. 
		 * Bir String nesnesinin Tamsayı ondalık yorumunu döndürür, böylece Dizeyi Tamsayıya dönüştürmek için kullanılır.
		 * 
		 * Integer.pareseInt(String);
		 * Belirtilen String parametresini temsil eden bir tamsayı nesnesi döndüren Tamsayı sınıfının statik bir yöntemidir .
		 * 
		 * Kısacası String'i int'e çevirmek için kullanılırlar.
		 */
		A = Integer.valueOf(a);
		B = Integer.valueOf(b);
		C = Integer.valueOf(c);
		D = Integer.valueOf(d);
		E = Integer.valueOf(e);
		F = Integer.valueOf(f);
		G = Integer.valueOf(g);
		H = Integer.valueOf(h);
		
		mx1 = Math.abs(B - C);
		mx2 = Math.abs(E - G);
		my1 = Math.abs(D - A);
		my2 = Math.abs(F - H);
		
		if (true) //Dikdörtgenlerin kesişmeme durumu , Aşağıdaki koşullardan hiçbiri doğru olmadığında 
		{			//bu if' e ait olan else çalışacak
		
			//Dikdörtgenlerin tek noktada kesişme durumu 
				if (SolAlt2.equals(SagUst1)) 
				{
					System.out.println("İki dikdörtgen tek noktada kesişiyor.");
					System.out.println("Kesişim noktası:" + SolAlt2);
				}
				else if (SolAlt1.equals(SagUst2))
					{
						System.out.println("İki dikdörtgen tek noktada kesişiyor.");
						System.out.println("Kesişim noktası:" + SolAlt1);
					}
		
		//Dikdörtgenlerin iki noktada kesişme durumu
				if ((A < E && E < C) && (B < F && F < D))
				{
					System.out.println("Dikdörtgenler iki noktada kesişiyor.");
					k1 = (e + "," + d); 
					k2 = (c + "," + f);
					System.out.println("Kesişim noktaları:" + "(" + k1 + ")" + " " +"(" + k2 + ")");
				}
		
		//Dikdörtgenlerin dört noktada kesişme durumu	
				if ((B < E && E < G) && (E < G && G < C))
				{
					if (mx1 > mx2)
					{
						if ((F < A && A < D) && (A < D && D < H))
						{
							if (my2 > my1)
							{
								System.out.println("Dikdörtgenler dört noktada kesişiyor.");
								k3 = (e + "," + b);
								k4 = (g + "," + b);
								k5 = (e + "," + d);
								k6 = (g + "," + h);
								System.out.print("Kesişim noktaları:" + "(" + k3 + ")" + " " +"(" + k4 + ")");
								System.out.println(" " + "(" + k5 + ")" + " " +"(" + k6 + ")");
							}
						}
					}
				}
		}		
		else
			System.out.print("Dikdörtgenler kesişmiyor");
		
		//Dikdörtgenlerin kesişmeme durumu
				/*if ((E > C) || (F > D) || (G < B) || ( C < E))
					System.out.println("Dikdörtgenler kesişmiyor.");
				(Kesişmeme durumu için alternatif kod)*/
	}
}
