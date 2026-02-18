class UberEats{
	public static double search(String foodName){
		double price = 0.0;
		if(foodName=="Dim Sum (Chicken)"){
			price=420.00;
			return price;
		}else if(foodName=="Momos (Steamed Veg)"){
			price=150.00;
			return price;
		}else if(foodName=="Momos (Tandoori Chicken)"){
			price=250.00;
			return price;
		}else if(foodName=="Sushi Roll (California Veg)"){
			price=650.00;
			return price;
		}else if(foodName=="Sushi Roll (Salmon)"){
			price=850.00;
			return price;
		}else if(foodName=="Tempura (Shrimp)"){
			price=720.00;
			return price;
		}else if(foodName=="Yakitori"){
			price=550.00;
			return price;
		}else if(foodName=="Gyoza"){
			price=600.00;
			return price;
		}else if(foodName=="Aloo Tikki Chaat"){
			price=120.00;
			return price;
		}else if(foodName=="Papdi Chaat"){
			price=110.00;
			return price;
		}else if(foodName=="Dahi Bhalla"){
			price=130.00;
			return price;
		}else if(foodName=="Pani Puri"){
			price=80.00;
			return price;
		}else if(foodName=="Sev Puri"){
			price=110.00;
			return price;
		}else if(foodName=="Bhel Puri"){
			price=90.00;
			return price;
		}else if(foodName=="Raj Kachori"){
			price=180.00;
			return price;
		}else if(foodName=="Katori Chaat"){
			price=150.00;
			return price;
		}else if(foodName=="Corn Bhel"){
			price=110.00;
			return price;
		}else if(foodName=="Samosa Chaat"){
			price=130.00;
			return price;
		}else if(foodName=="Pav Bhaji"){
			price=180.00;
			return price;
		}else if(foodName=="Keema Pav"){
			price=350.00;
			return price;
		}else if(foodName=="Vada Pav"){
			price=120.00;
			return price;
		}else if(foodName=="Dabeli"){
			price=80.00;
			return price;
		}else if(foodName=="Batata Vada"){
			price=70.00;
			return price;
		}else if(foodName=="Mirchi Bajji"){
			price=90.00;
			return price;
		}else if(foodName=="Paneer Pakora"){
			price=180.00;
			return price;
		}else if(foodName=="Bread Rolls"){
			price=120.00;
			return price;
		}else if(foodName=="Chicken Cutlet"){
			price=180.00;
			return price;
		}else if(foodName=="Vegetable Cutlet"){
			price=130.00;
			return price;
		}else if(foodName=="Fish Cutlet"){
			price=220.00;
			return price;
		}else if(foodName=="Mutton Cutlet"){
			price=280.00;
			return price;
		}else if(foodName=="Caprese Salad"){
			price=450.00;
			return price;
		}else if(foodName=="Caesar Salad"){
			price=380.00;
			return price;
		}else if(foodName=="Greek Salad"){
			price=420.00;
			return price;
		}else if(foodName=="Watermelon & Feta Salad"){
			price=400.00;
			return price;
		}else if(foodName=="Quinoa Salad"){
			price=480.00;
			return price;
		}else if(foodName=="Papaya Salad"){
			price=350.00;
			return price;
		}else if(foodName=="Tabbouleh"){
			price=380.00;
			return price;
		}else if(foodName=="Fattoush"){
			price=360.00;
			return price;
		}else if(foodName=="Russian Salad"){
			price=320.00;
			return price;
		}else if(foodName=="Coleslaw"){
			price=180.00;
			return price;
		}else if(foodName=="Tomato Soup"){
			price=180.00;
			return price;
		}else if(foodName=="Manchow Soup"){
			price=200.00;
			return price;
		}else if(foodName=="Sweet Corn Soup"){
			price=190.00;
			return price;
		}else if(foodName=="Hot & Sour Soup"){
			price=250.00;
			return price;
		}else if(foodName=="Lemon Coriander Soup"){
			price=210.00;
			return price;
		}else if(foodName=="French Onion Soup"){
			price=350.00;
			return price;
		}else if(foodName=="Mushroom Cappuccino Soup"){
			price=380.00;
			return price;
		}else if(foodName=="Pumpkin Sage Soup"){
			price=320.00;
			return price;
		}else if(foodName=="Minestrone Soup"){
			price=300.00;
			return price;
		}else if(foodName=="Clear Vegetable Soup"){
			price=160.00;
			return price;
		}else if(foodName=="Paneer Butter Masala"){
			price=380.00;
			return price;
		}else if(foodName=="Palak Paneer"){
			price=360.00;
			return price;
		}else if(foodName=="Kadai Paneer"){
			price=370.00;
			return price;
		}else if(foodName=="Shahi Paneer"){
			price=400.00;
			return price;
		}else if(foodName=="Paneer Lababdar"){
			price=390.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	public static double search(String foodName,int quantity){
		double price = 0.0;
		if(foodName=="Dim Sum (Chicken)"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Momos (Steamed Veg)"){
			price= 150.00*quantity;
			return price;
		}else if(foodName=="Momos (Tandoori Chicken)"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Sushi Roll (California Veg)"){
			price= 650.00*quantity;
			return price;
		}else if(foodName=="Sushi Roll (Salmon)"){
			price=850.00 *quantity;
			return price;
		}else if(foodName=="Tempura (Shrimp)"){
			price= 720.00*quantity;
			return price;
		}else if(foodName=="Yakitori"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Gyoza"){
			price= 600.00*quantity;
			return price;
		}else if(foodName=="Aloo Tikki Chaat"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Papdi Chaat"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Dahi Bhalla"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Pani Puri"){
			price= 80.00*quantity;
			return price;
		}else if(foodName=="Sev Puri"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Bhel Puri"){
			price= 90.00*quantity;
			return price;
		}else if(foodName=="Raj Kachori"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Katori Chaat"){
			price= 150.00*quantity;
			return price;
		}else if(foodName=="Corn Bhel"){
			price= 110.00*quantity;
			return price;
		}else if(foodName=="Samosa Chaat"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Pav Bhaji"){
			price=180.00 *quantity;
			return price;
		}else if(foodName=="Keema Pav"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Vada Pav"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Dabeli"){
			price= 80.00*quantity;
			return price;
		}else if(foodName=="Batata Vada"){
			price= 70.00*quantity;
			return price;
		}else if(foodName=="Mirchi Bajji"){
			price= 90.00*quantity;
			return price;
		}else if(foodName=="Paneer Pakora"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Bread Rolls"){
			price= 120.00*quantity;
			return price;
		}else if(foodName=="Chicken Cutlet"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Vegetable Cutlet"){
			price= 130.00*quantity;
			return price;
		}else if(foodName=="Fish Cutlet"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Mutton Cutlet"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Caprese Salad"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Caesar Salad"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Greek Salad"){
			price= 420.00;
			return price;
		}else if(foodName=="Watermelon & Feta Salad"){
			price= 400.00*quantity;
			return price;
		}else if(foodName=="Quinoa Salad"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Papaya Salad"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Tabbouleh"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Fattoush"){
			price= 360.00*quantity;
			return price;
		}else if(foodName=="Russian Salad"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Coleslaw"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Tomato Soup"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Manchow Soup"){
			price= 200.00*quantity;
			return price;
		}else if(foodName=="Sweet Corn Soup"){
			price= 190.00*quantity;
			return price;
		}else if(foodName=="Hot & Sour Soup"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Lemon Coriander Soup"){
			price= 210.00*quantity;
			return price;
		}else if(foodName=="French Onion Soup"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Mushroom Cappuccino Soup"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Pumpkin Sage Soup"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Minestrone Soup"){
			price= 300.00*quantity;
			return price;
		}else if(foodName=="Clear Vegetable Soup"){
			price= 160.00*quantity;
			return price;
		}else if(foodName=="Paneer Butter Masala"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Palak Paneer"){
			price= 360.00*quantity;
			return price;
		}else if(foodName=="Kadai Paneer"){
			price= 370.00*quantity;
			return price;
		}else if(foodName=="Shahi Paneer"){
			price= 400.00*quantity;
			return price;
		}else if(foodName=="Paneer Lababdar"){
			price= 390.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	
}