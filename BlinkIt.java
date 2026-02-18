class BlinkIt{
	public static double search(String foodName){
		double price = 0.0;

		if(foodName=="Veg Pulao"){
			price=250.00;
			return price;
		}else if(foodName=="Jeera Rice"){
			price=180.00;
			return price;
		}else if(foodName=="Lemon Rice"){
			price=180.00;
			return price;
		}else if(foodName=="Curd Rice"){
			price=150.00;
			return price;
		}else if(foodName=="Tamarind Rice"){
			price=180.00;
			return price;
		}else if(foodName=="Tomato Rice"){
			price=180.00;
			return price;
		}else if(foodName=="Schezwan Fried Rice (Veg)"){
			price=280.00;
			return price;
		}else if(foodName=="Egg Fried Rice"){
			price=320.00;
			return price;
		}else if(foodName=="Chicken Fried Rice"){
			price=380.00;
			return price;
		}else if(foodName=="Burnt Garlic Fried Rice"){
			price=320.00;
			return price;
		}else if(foodName=="Veg Hakka Noodles"){
			price=260.00;
			return price;
		}else if(foodName=="Chicken Hakka Noodles"){
			price=380.00;
			return price;
		}else if(foodName=="Schezwan Noodles (Non-Veg)"){
			price=400.00;
			return price;
		}else if(foodName=="Chili Garlic Noodles"){
			price=320.00;
			return price;
		}else if(foodName=="Singapore Rice Noodles"){
			price=380.00;
			return price;
		}else if(foodName=="American Chopsuey"){
			price=450.00;
			return price;
		}else if(foodName=="Chinese Chopsuey (Veg)"){
			price=380.00;
			return price;
		}else if(foodName=="Phad Thai (Veg)"){
			price=550.00;
			return price;
		}else if(foodName=="Pad See Ew (Chicken)"){
			price=620.00;
			return price;
		}else if(foodName=="Yaki Udon"){
			price=680.00;
			return price;
		}else if(foodName=="Ramen (Chicken)"){
			price=750.00;
			return price;
		}else if(foodName=="Ramen (Pork)"){
			price=850.00;
			return price;
		}else if(foodName=="Steamed Rice (Plain)"){
			price=120.00;
			return price;
		}else if(foodName=="Brown Rice (Plain)"){
			price=180.00;
			return price;
		}else if(foodName=="Sticky Rice"){
			price=220.00;
			return price;
		}else if(foodName=="Plain Tandoori Roti"){
			price=30.00;
			return price;
		}else if(foodName=="Butter Roti"){
			price=40.00;
			return price;
		}else if(foodName=="Plain Naan"){
			price=60.00;
			return price;
		}else if(foodName=="Butter Naan"){
			price=80.00;
			return price;
		}else if(foodName=="Garlic Naan"){
			price=100.00;
			return price;
		}else if(foodName=="Cheese Naan"){
			price=150.00;
			return price;
		}else if(foodName=="Peshawari Naan"){
			price=180.00;
			return price;
		}else if(foodName=="Missi Roti"){
			price=60.00;
			return price;
		}else if(foodName=="Rumali Roti"){
			price=60.00;
			return price;
		}else if(foodName=="Lachha Paratha"){
			price=80.00;
			return price;
		}else if(foodName=="Aloo Kulcha"){
			price=120.00;
			return price;
		}else if(foodName=="Paneer Kulcha"){
			price=150.00;
			return price;
		}else if(foodName=="Keema Naan"){
			price=280.00;
			return price;
		}else if(foodName=="Phulka"){
			price=20.00;
			return price;
		}else if(foodName=="Poori (per plate)"){
			price=80.00;
			return price;
		}else if(foodName=="Bhatura (single)"){
			price=60.00;
			return price;
		}else if(foodName=="Puran Poli"){
			price=100.00;
			return price;
		}else if(foodName=="Bajra Roti"){
			price=50.00;
			return price;
		}else if(foodName=="Jowar Roti"){
			price=50.00;
			return price;
		}else if(foodName=="Makki Di Roti"){
			price=60.00;
			return price;
		}else if(foodName=="Appam (Single)"){
			price=40.00;
			return price;
		}else if(foodName=="Idiyappam"){
			price=80.00;
			return price;
		}else if(foodName=="Malabar Parotta"){
			price=60.00;
			return price;
		}else if(foodName=="Garlic Bread sticks"){
			price=150.00;
			return price;
		}else if(foodName=="Focaccia Bread"){
			price=180.00;
			return price;
		}else if(foodName=="Garlic Knots"){
			price=140.00;
			return price;
		}else if(foodName=="Brioche Bun"){
			price=80.00;
			return price;
		}else if(foodName=="Sourdough Bread (Loaf)"){
			price=250.00;
			return price;
		}else if(foodName=="Pita Bread (per unit)"){
			price=60.00;
			return price;
		}else if(foodName=="Corn Tortilla (per unit)"){
			price=40.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}

	public static double search(String foodName,int quantity){
		double price = 0.0;

		if(foodName=="Veg Pulao"){
			price=250.00*quantity;
			return price;
		}else if(foodName=="Jeera Rice"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Lemon Rice"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Curd Rice"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Tamarind Rice"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Tomato Rice"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Schezwan Fried Rice (Veg)"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Egg Fried Rice"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Chicken Fried Rice"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Burnt Garlic Fried Rice"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Veg Hakka Noodles"){
			price=260.00*quantity;
			return price;
		}else if(foodName=="Chicken Hakka Noodles"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Schezwan Noodles (Non-Veg)"){
			price=400.00*quantity;
			return price;
		}else if(foodName=="Chili Garlic Noodles"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Singapore Rice Noodles"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="American Chopsuey"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Chinese Chopsuey (Veg)"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Phad Thai (Veg)"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Pad See Ew (Chicken)"){
			price=620.00*quantity;
			return price;
		}else if(foodName=="Yaki Udon"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Ramen (Chicken)"){
			price=750.00*quantity;
			return price;
		}else if(foodName=="Ramen (Pork)"){
			price=850.00*quantity;
			return price;
		}else if(foodName=="Steamed Rice (Plain)"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Brown Rice (Plain)"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Sticky Rice"){
			price=220.00*quantity;
			return price;
		}else if(foodName=="Plain Tandoori Roti"){
			price=30.00*quantity;
			return price;
		}else if(foodName=="Butter Roti"){
			price=40.00*quantity;
			return price;
		}else if(foodName=="Plain Naan"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Butter Naan"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Garlic Naan"){
			price=100.00*quantity;
			return price;
		}else if(foodName=="Cheese Naan"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Peshawari Naan"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Missi Roti"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Rumali Roti"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Lachha Paratha"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Aloo Kulcha"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Paneer Kulcha"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Keema Naan"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Phulka"){
			price=20.00*quantity;
			return price;
		}else if(foodName=="Poori (per plate)"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Bhatura (single)"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Puran Poli"){
			price=100.00*quantity;
			return price;
		}else if(foodName=="Bajra Roti"){
			price=50.00*quantity;
			return price;
		}else if(foodName=="Jowar Roti"){
			price=50.00*quantity;
			return price;
		}else if(foodName=="Makki Di Roti"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Appam (Single)"){
			price=40.00*quantity;
			return price;
		}else if(foodName=="Idiyappam"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Malabar Parotta"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Garlic Bread sticks"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Focaccia Bread"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Garlic Knots"){
			price=140.00*quantity;
			return price;
		}else if(foodName=="Brioche Bun"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Sourdough Bread (Loaf)"){
			price=250.00*quantity;
			return price;
		}else if(foodName=="Pita Bread (per unit)"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Corn Tortilla (per unit)"){
			price=40.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
}
