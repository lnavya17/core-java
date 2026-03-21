public class TvExecutor {
	public static void main(String[] args) {

		Channel c1 = new Channel("ESPN", "Sports", 550.25);
		Tv t1 = new Tv(1001, "Samsung", "OLED", c1);
		t1.getTvDetails();
		System.out.println("-------------------------");

		Channel c2 = new Channel("HBO", "Movies", 612.50);
		Tv t2 = new Tv(1002, "Sony", "Bravia XR", c2);
		t2.getTvDetails();
		System.out.println("-------------------------");

		Channel c3 = new Channel("BBC World", "News", 480.15);
		Tv t3 = new Tv(1003, "LG", "QNED", c3);
		t3.getTvDetails();
		System.out.println("-------------------------");

		Channel c4 = new Channel("National Geographic", "Documentary", 720.80);
		Tv t4 = new Tv(1004, "TCL", "Mini-LED", c4);
		t4.getTvDetails();
		System.out.println("-------------------------");

		Channel c5 = new Channel("MTV", "Music", 101.5);
		Tv t5 = new Tv(1005, "Panasonic", "LED", c5);
		t5.getTvDetails();
		System.out.println("-------------------------");

		Channel c6 = new Channel("Cartoon Network", "Animation", 330.45);
		Tv t6 = new Tv(1006, "Hisense", "Laser TV", c6);
		t6.getTvDetails();
		System.out.println("-------------------------");

		Channel c7 = new Channel("Food Network", "Lifestyle", 415.20);
		Tv t7 = new Tv(1007, "Vizio", "Quantum Dot", c7);
		t7.getTvDetails();
		System.out.println("-------------------------");

		Channel c8 = new Channel("Discovery", "Science", 590.00);
		Tv t8 = new Tv(1008, "Xiaomi", "4K LED", c8);
		t8.getTvDetails();
		System.out.println("-------------------------");

		Channel c9 = new Channel("Star Sports", "Sports", 555.55);
		Tv t9 = new Tv(1009, "OnePlus", "QLED", c9);
		t9.getTvDetails();
		System.out.println("-------------------------");

		Channel c10 = new Channel("CNN", "News", 490.75);
		Tv t10 = new Tv(1010, "Philips", "Ambilight", c10);
		t10.getTvDetails();
		System.out.println("-------------------------");

		Channel c11 = new Channel("History TV18", "History", 660.30);
		Tv t11 = new Tv(1011, "Sharp", "Aquos", c11);
		t11.getTvDetails();
		System.out.println("-------------------------");

		Channel c12 = new Channel("Comedy Central", "Entertainment", 310.10);
		Tv t12 = new Tv(1012, "Toshiba", "LCD", c12);
		t12.getTvDetails();
		System.out.println("-------------------------");

		Channel c13 = new Channel("Animax", "Anime", 220.90);
		Tv t13 = new Tv(1013, "Acer", "OLED", c13);
		t13.getTvDetails();
		System.out.println("-------------------------");

		Channel c14 = new Channel("Bloomberg", "Business", 510.40);
		Tv t14 = new Tv(1014, "Apple", "Retina", c14);
		t14.getTvDetails();
		System.out.println("-------------------------");

		Channel c15 = new Channel("Weather Channel", "Information", 180.25);
		Tv t15 = new Tv(1015, "Insignia", "LED", c15);
		t15.getTvDetails();
		System.out.println("-------------------------");

		Channel c16 = new Channel("TLC", "Reality", 440.60);
		Tv t16 = new Tv(1016, "Sceptre", "Full HD", c16);
		t16.getTvDetails();
		System.out.println("-------------------------");

		Channel c17 = new Channel("Sky News", "News", 475.00);
		Tv t17 = new Tv(1017, "Haier", "Crystal Clear", c17);
		t17.getTvDetails();
		System.out.println("-------------------------");

		Channel c18 = new Channel("Sony PIX", "Movies", 625.35);
		Tv t18 = new Tv(1018, "Nokia", "Smart LED", c18);
		t18.getTvDetails();
		System.out.println("-------------------------");

		Channel c19 = new Channel("Animal Planet", "Nature", 710.15);
		Tv t19 = new Tv(1019, "Realme", "SLED", c19);
		t19.getTvDetails();
		System.out.println("-------------------------");

		Channel c20 = new Channel("Al Jazeera", "Global News", 505.45);
		Tv t20 = new Tv(1020, "Sansui", "Bezel-less", c20);
		t20.getTvDetails();
		System.out.println("-------------------------");
	}
}