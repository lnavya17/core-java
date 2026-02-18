class Swiggy{
	public static double search(String foodName){
		double price = 0.0;
		if(foodName=="Crepes"){
			price=380.00;
			return price;
		}else if(foodName=="Turkish Eggs"){
			price=420.00;
			return price;
		}else if(foodName=="Loco Moco"){
			price=500.00;
			return price;
		}else if(foodName=="Chilaquiles"){
			price=450.00;
			return price;
		}else if(foodName=="Huevos Rancheros"){
			price=480.00;
			return price;
		}else if(foodName=="Paneer Tikka"){
			price=320.00;
			return price;
		}else if(foodName=="Hara Bhara Kabab"){
			price=280.00;
			return price;
		}else if(foodName=="Crispy Corn"){
			price=220.00;
			return price;
		}else if(foodName=="Honey Chili Potato"){
			price=250.00;
			return price;
		}else if(foodName=="Veg Spring Rolls"){
			price=240.00;
			return price;
		}else if(foodName=="Mushroom Duplex"){
			price=350.00;
			return price;
		}else if(foodName=="Dahi Ke Sholay"){
			price=300.00;
			return price;
		}else if(foodName=="Soya Chaap"){
			price=280.00;
			return price;
		}else if(foodName=="Vegetable Manchurian"){
			price=240.00;
			return price;
		}else if(foodName=="Paneer 65"){
			price=300.00;
			return price;
		}else if(foodName=="Gobi 65"){
			price=220.00;
			return price;
		}else if(foodName=="Corn Salt and Pepper"){
			price=240.00;
			return price;
		}else if(foodName=="Bruschetta"){
			price=320.00;
			return price;
		}else if(foodName=="Mozzarella Sticks"){
			price=350.00;
			return price;
		}else if(foodName=="Falafel with Hummus"){
			price=380.00;
			return price;
		}else if(foodName=="Nachos"){
			price=450.00;
			return price;
		}else if(foodName=="Onion Rings"){
			price=180.00;
			return price;
		}else if(foodName=="Stuffed Mushrooms"){
			price=340.00;
			return price;
		}else if(foodName=="Dynamite Cauliflower"){
			price=360.00;
			return price;
		}else if(foodName=="Cheese Corn Balls"){
			price=280.00;
			return price;
		}else if(foodName=="Chicken Tikka"){
			price=420.00;
			return price;
		}else if(foodName=="Chicken Lollipop"){
			price=380.00;
			return price;
		}else if(foodName=="Mutton Seekh Kabab"){
			price=550.00;
			return price;
		}else if(foodName=="Fish Finger"){
			price=480.00;
			return price;
		}else if(foodName=="Golden Fried Prawns"){
			price=650.00;
			return price;
		}else if(foodName=="Chicken Wings"){
			price=420.00;
			return price;
		}else if(foodName=="Amritsari Fish Fry"){
			price=520.00;
			return price;
		}else if(foodName=="Tangdi Kabab"){
			price=450.00;
			return price;
		}else if(foodName=="Reshmi Kabab"){
			price=420.00;
			return price;
		}else if(foodName=="Chili Chicken"){
			price=380.00;
			return price;
		}else if(foodName=="Apollo Fish"){
			price=540.00;
			return price;
		}else if(foodName=="Dragon Chicken"){
			price=400.00;
			return price;
		}else if(foodName=="Lemon Butter Garlic Prawns -"){
			price=680.00;
			return price;
		}else if(foodName=="Calamari Fritters"){
			price=580.00;
			return price;
		}else if(foodName=="Galouti Kabab"){
			price=600.00;
			return price;
		}else if(foodName=="Shami Kabab"){
			price=520.00;
			return price;
		}else if(foodName=="Tunday Kabab"){
			price=580.00;
			return price;
		}else if(foodName=="Chicken Malai Tikka"){
			price=450.00;
			return price;
		}else if(foodName=="Drums of Heaven"){
			price=420.00;
			return price;
		}else if(foodName=="Satay Chicken with Peanut Sauce"){
			price=480.00;
			return price;
		}else if(foodName=="Tandoori Prawns"){
			price=750.00;
			return price;
		}else if(foodName=="Boti Kabab"){
			price=620.00;
			return price;
		}else if(foodName=="Keema Samosa"){
			price=250.00;
			return price;
		}else if(foodName=="Devilled Eggs"){
			price=280.00;
			return price;
		}else if(foodName=="Crab Cakes"){
			price=850.00;
			return price;
		}else if(foodName=="Bacon Wrapped Dates"){
			price=550.00;
			return price;
		}else if(foodName=="Stuffed Zucchini Boats"){
			price=380.00;
			return price;
		}else if(foodName=="Spanakopita"){
			price=450.00;
			return price;
		}else if(foodName=="Empanadas"){
			price=320.00;
			return price;
		}else if(foodName=="Dim Sum (Veg)"){
			price=350.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	public static double search(String foodName,int quantity){
		double price = 0.0;
		if(foodName=="Crepes"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Turkish Eggs"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Loco Moco"){
			price= 500.00*quantity;
			return price;
		}else if(foodName=="Chilaquiles"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Huevos Rancheros"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Paneer Tikka"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Hara Bhara Kabab"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Crispy Corn"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Honey Chili Potato"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Veg Spring Rolls"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Mushroom Duplex"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Dahi Ke Sholay"){
			price= 300.00*quantity;
			return price;
		}else if(foodName=="Soya Chaap"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Vegetable Manchurian"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Paneer 65"){
			price= 300.00*quantity;
			return price;
		}else if(foodName=="Gobi 65"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Corn Salt and Pepper"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Bruschetta"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Mozzarella Sticks"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Falafel with Hummus"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Nachos"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Onion Rings"){
			price= 180.00*quantity;
			return price;
		}else if(foodName=="Stuffed Mushrooms"){
			price= 340.00*quantity;
			return price;
		}else if(foodName=="Dynamite Cauliflower"){
			price= 360.00*quantity;
			return price;
		}else if(foodName=="Cheese Corn Balls"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Chicken Tikka"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Chicken Lollipop"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Mutton Seekh Kabab"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Fish Finger"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Golden Fried Prawns"){
			price= 650.00*quantity;
			return price;
		}else if(foodName=="Chicken Wings"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Amritsari Fish Fry"){
			price= 520.00*quantity;
			return price;
		}else if(foodName=="Tangdi Kabab"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Reshmi Kabab"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Chili Chicken"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Apollo Fish"){
			price= 540.00*quantity;
			return price;
		}else if(foodName=="Dragon Chicken"){
			price= 400.00*quantity;
			return price;
		}else if(foodName=="Lemon Butter Garlic Prawns"){
			price=680.00 *quantity;
			return price;
		}else if(foodName=="Calamari Fritters"){
			price= 580.00*quantity;
			return price;
		}else if(foodName=="Galouti Kabab"){
			price= 600.00*quantity;
			return price;
		}else if(foodName=="Shami Kabab"){
			price= 520.00*quantity;
			return price;
		}else if(foodName=="Tunday Kabab"){
			price= 580.00*quantity;
			return price;
		}else if(foodName=="Chicken Malai Tikka"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Drums of Heaven"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Satay Chicken with Peanut Sauce"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Tandoori Prawns"){
			price= 750.00*quantity;
			return price;
		}else if(foodName=="Boti Kabab"){
			price= 620.00*quantity;
			return price;
		}else if(foodName=="Keema Samosa"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Devilled Eggs"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Crab Cakes"){
			price= 850.00*quantity;
			return price;
		}else if(foodName=="Bacon Wrapped Dates"){
			price=550.00 *quantity;
			return price;
		}else if(foodName=="Stuffed Zucchini Boats"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Spanakopita"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Empanadas"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Dim Sum (Veg)"){
			price= 350.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	
}