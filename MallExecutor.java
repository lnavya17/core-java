public class MallExecutor {
    public static void main(String[] args) {

        Shop s1 = new Shop("Zara","Apparel",1);
		Mall m1 = new Mall(101,"Phoenix Marketcity","Mumbai",s1);
		m1.getMallDetails();
		System.out.println("-------------------------");

		Shop s2 = new Shop("H&M","Fashion",0);
		Mall m2 = new Mall(102,"Select Citywalk","New Delhi",s2);
		m2.getMallDetails();
		System.out.println("-------------------------");

		Shop s3 = new Shop("PVR Cinemas","Entertainment",4);
		Mall m3 = new Mall(103,"Forum Falcon","Bengaluru",s3);
		m3.getMallDetails();
		System.out.println("-------------------------");

		Shop s4 = new Shop("Lulu Hypermarket","Grocery",0);
		Mall m4 = new Mall(104,"Lulu Mall","Kochi",s4);
		m4.getMallDetails();
		System.out.println("-------------------------");

		Shop s5 = new Shop("Starbucks","Cafe",2);
		Mall m5 = new Mall(105,"Mantri Square","Bengaluru",s5);
		m5.getMallDetails();
		System.out.println("-------------------------");

		Shop s6 = new Shop("Adidas","Sports",3);
		Mall m6 = new Mall(106,"DLF Mall of India","Noida",s6);
		m6.getMallDetails();
		System.out.println("-------------------------");

		Shop s7 = new Shop("Apple Store","Electronics",1);
		Mall m7 = new Mall(107,"Elante Mall","Chandigarh",s7);
		m7.getMallDetails();
		System.out.println("-------------------------");

		Shop s8 = new Shop("Decathlon","Sports",0);
		Mall m8 = new Mall(108,"Viviana Mall","Thane",s8);
		m8.getMallDetails();
		System.out.println("-------------------------");

		Shop s9 = new Shop("Hamleys","Toys",3);
		Mall m9 = new Mall(109,"Ambience Mall","Gurgaon",s9);
		m9.getMallDetails();
		System.out.println("-------------------------");

		Shop s10 = new Shop("Sephora","Beauty",1);
		Mall m10 = new Mall(110,"Nexus Seawoods","Navi Mumbai",s10);
		m10.getMallDetails();
		System.out.println("-------------------------");

		Shop s11 = new Shop("Shoppers Stop","Department Store",0);
		Mall m11 = new Mall(111,"South City Mall","Kolkata",s11);
		m11.getMallDetails();
		System.out.println("-------------------------");

		Shop s12 = new Shop("Lifestyle","Fashion",1);
		Mall m12 = new Mall(112,"Express Avenue","Chennai",s12);
		m12.getMallDetails();
		System.out.println("-------------------------");

		Shop s13 = new Shop("IKEA","Furniture",0);
		Mall m13 = new Mall(113,"Inorbit Mall","Hyderabad",s13);
		m13.getMallDetails();
		System.out.println("-------------------------");

		Shop s14 = new Shop("Nike","Footwear",2);
		Mall m14 = new Mall(114,"Orion Mall","Bengaluru",s14);
		m14.getMallDetails();
		System.out.println("-------------------------");

		Shop s15 = new Shop("Levi's","Apparel",1);
		Mall m15 = new Mall(115,"Pacific Mall","Dehradun",s15);
		m15.getMallDetails();
		System.out.println("-------------------------");

		Shop s16 = new Shop("Hard Rock Cafe","Restaurant",4);
		Mall m16 = new Mall(116,"GVK One","Hyderabad",s16);
		m16.getMallDetails();
		System.out.println("-------------------------");

		Shop s17 = new Shop("Pantaloons","Fashion",0);
		Mall m17 = new Mall(117,"Z Square Mall","Kanpur",s17);
		m17.getMallDetails();
		System.out.println("-------------------------");

		Shop s18 = new Shop("Gucci","Luxury",1);
		Mall m18 = new Mall(118,"Quest Mall","Kolkata",s18);
		m18.getMallDetails();
		System.out.println("-------------------------");

		Shop s19 = new Shop("Skechers","Footwear",2);
		Mall m19 = new Mall(119,"Amanora Mall","Pune",s19);
		m19.getMallDetails();
		System.out.println("-------------------------");

		Shop s20 = new Shop("Dior","Beauty",1);
		Mall m20 = new Mall(120,"High Street Phoenix","Mumbai",s20);
		m20.getMallDetails();
		System.out.println("-------------------------");
    }
}