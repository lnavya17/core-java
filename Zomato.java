class Zomato{
	public static double search(String foodName){
		double price = 0.0;
		if(foodName=="Masala Dosa"){
			price=120.00;
			return price;
		}else if(foodName=="Idli Sambar"){
			price=70.00;
			return price;
		}else if(foodName=="Paneer Paratha"){
			price=110.00;
			return price;
		}else if(foodName=="Chole Bhature"){
			price=180.00;
			return price;
		}else if(foodName=="Poha with Sev"){
			price=60.00;
			return price;
		}else if(foodName=="Medhu Vada"){
			price=80.00;
			return price;
		}else if(foodName=="Aloo Poori"){
			price=140.00;
			return price;
		}else if(foodName=="Upma"){
			price=70.00;
			return price;
		}else if(foodName=="Misal Pav"){
			price=150.00;
			return price;
		}else if(foodName=="Sabudana Khichdi"){
			price=120.00;
			return price;
		}else if(foodName=="Appam with Stew"){
			price=220.00;
			return price;
		}else if(foodName=="Uttapam"){
			price=130.00;
			return price;
		}else if(foodName=="Rava Idli"){
			price=90.00;
			return price;
		}else if(foodName=="Puri Bhaji"){
			price=130.00;
			return price;
		}else if(foodName=="Akki Roti"){
			price=110.00;
			return price;
		}else if(foodName=="Besan Chilla"){
			price=90.00;
			return price;
		}else if(foodName=="Bread Omlette"){
			price=100.00;
			return price;
		}else if(foodName=="Thepla with Curd"){
			price=120.00;
			return price;
		}else if(foodName=="Vada Pav"){
			price=60.00;
			return price;
		}else if(foodName=="Classic Pancakes with Syrup"){
			price=280.00;
			return price;
		}else if(foodName=="Eggs Benedict"){
			price=450;
			return price;
		}else if(foodName=="French Toast"){
			price=250.00;
			return price;
		}else if(foodName=="Avocado Toast"){
			price=550.00;
			return price;
		}else if(foodName=="Belgian Waffles"){
			price=320.00;
			return price;
		}else if(foodName=="Shakshuka"){
			price=380.00;
			return price;
		}else if(foodName=="English Breakfast Platter"){
			price=650.00;
			return price;
		}else if(foodName=="Blueberry Muffins"){
			price=150.00;
			return price;
		}else if(foodName=="Croissant"){
			price=180.00;
			return price;
		}else if(foodName=="Granola Bowl with Yogurt"){
			price=350.00;
			return price;
		}else if(foodName=="Omelette"){
			price=240.00;
			return price;
		}else if(foodName=="Scrambled Eggs on Sourdough"){
			price=300.00;
			return price;
		}else if(foodName=="Smoothie Bowl"){
			price=480.00;
			return price;
		}else if(foodName=="Chia Seed Pudding"){
			price=320.00;
			return price;
		}else if(foodName=="Breakfast Burrito"){
			price=380.00;
			return price;
		}else if(foodName=="Rice Porridge"){
			price=200.00;
			return price;
		}else if(foodName=="Tofu Scramble"){
			price=280.00;
			return price;
		}else if(foodName=="Cornflakes with Milk"){
			price=120.00;
			return price;
		}else if(foodName=="Bacon and Egg Roll"){
			price=350.00;
			return price;
		}else if(foodName=="Bagel with Cream Cheese"){
			price=280.00;
			return price;
		}else if(foodName=="Steamed Bao"){
			price=220.00;
			return price;
		}else if(foodName=="Pesarattu"){
			price=130.00;
			return price;
		}else if(foodName=="Kanchipuram Idli"){
			price=110.00;
			return price;
		}else if(foodName=="Neer Dosa"){
			price=120.00;
			return price;
		}else if(foodName=="Kulcha with Chole"){
			price=190.00;
			return price;
		}else if(foodName=="Methi Muthiya"){
			price=140.00;
			return price;
		}else if(foodName=="Handvo"){
			price=160.00;
			return price;
		}else if(foodName=="Dal Pakwan"){
			price=180.00;
			return price;
		}else if(foodName=="Kachori Sabzi"){
			price=90.00;
			return price;
		}else if(foodName=="Bread Pakora"){
			price=70.00;
			return price;
		}else if(foodName=="Samosa Pav"){
			price=60.00;
			return price;
		}else if(foodName=="Dhokla"){
			price=80.00;
			return price;
		}else if(foodName=="Khandvi"){
			price=110.00;
			return price;
		}else if(foodName=="Quiche Lorraine"){
			price=420.00;
			return price;
		}else if(foodName=="Frittata"){
			price=350.00;
			return price;
		}else if(foodName=="Dutch Baby Pancake"){
			price=400.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	public static double search(String foodName,int quantity){
		double price = 0.0;
		if(foodName=="Masala Dosa"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Idli Sambar"){
			price= 70.00*quantity;
			return price;
		}else if(foodName=="Paneer Paratha"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Chole Bhature"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Poha with Sev"){
			price= 60.00*quantity;
			return price;
		}else if(foodName=="Medhu Vada"){
			price= 80.00*quantity;
			return price;
		}else if(foodName=="Aloo Poori"){
			price= 140.00*quantity;
			return price;
		}else if(foodName=="Upma"){
			price= 70.00*quantity;
			return price;
		}else if(foodName=="Misal Pav"){
			price= 150.00*quantity;
			return price;
		}else if(foodName=="Sabudana Khichdi"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Appam with Stew"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Uttapam"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Rava Idli"){
			price= 90.00*quantity;
			return price;
		}else if(foodName=="Puri Bhaji"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Akki Roti"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Besan Chilla"){
			price=90.00 *quantity;
			return price;
		}else if(foodName=="Bread Omlette"){
			price= 100.00*quantity;
			return price;
		}else if(foodName=="Thepla with Curd"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Vada Pav"){
			price= 60.00*quantity;
			return price;
		}else if(foodName=="Classic Pancakes with Syrup"){
			price=280.00 *quantity;
			return price;
		}else if(foodName=="Eggs Benedict"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="French Toast"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Avocado Toast"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Belgian Waffles"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Shakshuka"){
			price=380.00 *quantity;
			return price;
		}else if(foodName=="English Breakfast Platter"){
			price= 650.00*quantity;
			return price;
		}else if(foodName=="Blueberry Muffins"){
			price= 150.00*quantity;
			return price;
		}else if(foodName=="Croissant"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Granola Bowl with Yogurt"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Omelette"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Scrambled Eggs on Sourdough"){
			price= 300.00*quantity;
			return price;
		}else if(foodName=="Smoothie Bowl"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Chia Seed Pudding"){
			price=320.00 *quantity;
			return price;
		}else if(foodName=="Breakfast Burrito"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Rice Porridge"){
			price= 200.00*quantity;
			return price;
		}else if(foodName=="Tofu Scramble"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Cornflakes with Milk"){
			price=120.00 *quantity;
			return price;
		}else if(foodName=="Bacon and Egg Roll"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Bagel with Cream Cheese"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Steamed Bao"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Pesarattu"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Kanchipuram Idli"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Neer Dosa"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Kulcha with Chole"){
			price= 190.00*quantity;
			return price;
		}else if(foodName=="Methi Muthiya"){
			price= 140.00*quantity;
			return price;
		}else if(foodName=="Handvo"){
			price= 160.00*quantity;
			return price;
		}else if(foodName=="Dal Pakwan"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Kachori Sabzi"){
			price= 90.00*quantity;
			return price;
		}else if(foodName=="Bread Pakora"){
			price= 70.00*quantity;
			return price;
		}else if(foodName=="Samosa Pav"){
			price= 60.00*quantity;
			return price;
		}else if(foodName=="Dhokla"){
			price= 80.00*quantity;
			return price;
		}else if(foodName=="Khandvi"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Quiche Lorraine"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Frittata"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Dutch Baby Pancake"){
			price= 400*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	
}