class Zepto{
	public static double search(String foodName){
		double price = 0.0;

		if(foodName=="Chicken Kiev"){
			price=680.00;
			return price;
		}else if(foodName=="Beef Stroganoff"){
			price=950.00;
			return price;
		}else if(foodName=="Shepherd’s Pie (Lamb)"){
			price=780.00;
			return price;
		}else if(foodName=="Coquilles Saint-Jacques"){
			price=1500.00;
			return price;
		}else if(foodName=="Duck Confit"){
			price=1800.00;
			return price;
		}else if(foodName=="Turkey Roast"){
			price=2200.00;
			return price;
		}else if(foodName=="Spaghetti Carbonara (Pork)"){
			price=680.00;
			return price;
		}else if(foodName=="Spaghetti Bolognese"){
			price=650.00;
			return price;
		}else if(foodName=="Lasagna (Beef/Chicken)"){
			price=680.00;
			return price;
		}else if(foodName=="Chicken Alfredo"){
			price=580.00;
			return price;
		}else if(foodName=="Seafood Paella"){
			price=1200.00;
			return price;
		}else if(foodName=="Jambalaya"){
			price=850.00;
			return price;
		}else if(foodName=="Gumbo"){
			price=800.00;
			return price;
		}else if(foodName=="Kung Pao Chicken"){
			price=520.00;
			return price;
		}else if(foodName=="Chicken in Black Bean Sauce"){
			price=520.00;
			return price;
		}else if(foodName=="Sweet and Sour Chicken"){
			price=480.00;
			return price;
		}else if(foodName=="Chicken Thai Green Curry"){
			price=650.00;
			return price;
		}else if(foodName=="Massaman Lamb Curry"){
			price=850.00;
			return price;
		}else if(foodName=="Chicken Katsu"){
			price=620.00;
			return price;
		}else if(foodName=="Beef Teriyaki"){
			price=950.00;
			return price;
		}else if(foodName=="Pork Belly (Crispy)"){
			price=850.00;
			return price;
		}else if(foodName=="Szechuan Fish"){
			price=580.00;
			return price;
		}else if(foodName=="Chicken Quesadilla"){
			price=450.00;
			return price;
		}else if(foodName=="Chicken Enchiladas"){
			price=480.00;
			return price;
		}else if(foodName=="Fish Tacos"){
			price=550.00;
			return price;
		}else if(foodName=="Beef Burger (Double Cheese)"){
			price=650.00;
			return price;
		}else if(foodName=="Chicken Zinger Burger"){
			price=400.00;
			return price;
		}else if(foodName=="Pulled Pork Burger"){
			price=620.00;
			return price;
		}else if(foodName=="Egg Curry (Masala)"){
			price=280.00;
			return price;
		}else if(foodName=="Egg Bhurji"){
			price=180.00;
			return price;
		}else if(foodName=="Chicken Handi"){
			price=450.00;
			return price;
		}else if(foodName=="Mutton Handi"){
			price=680.00;
			return price;
		}else if(foodName=="Hyderabadi Chicken Curry"){
			price=480.00;
			return price;
		}else if(foodName=="Prawn Balchao"){
			price=680.00;
			return price;
		}else if(foodName=="Chicken Cafreal"){
			price=520.00;
			return price;
		}else if(foodName=="Xacuti (Chicken)"){
			price=550.00;
			return price;
		}else if(foodName=="Mutton Sukka"){
			price=650.00;
			return price;
		}else if(foodName=="Coorg Pandi Curry (Pork)"){
			price=750.00;
			return price;
		}else if(foodName=="Keema Matar"){
			price=550.00;
			return price;
		}else if(foodName=="Chicken Liver Masala"){
			price=350.00;
			return price;
		}else if(foodName=="Chicken Gizzard Fry"){
			price=320.00;
			return price;
		}else if(foodName=="Brain Masala (Bheja Fry)"){
			price=580.00;
			return price;
		}else if(foodName=="Chicken Saagwala"){
			price=450.00;
			return price;
		}else if(foodName=="Fish Tikka Masala"){
			price=550.00;
			return price;
		}else if(foodName=="Mixed Meat Mixed Sizzler"){
			price=1100.00;
			return price;
		}else if(foodName=="Veg Dum Biryani"){
			price=320.00;
			return price;
		}else if(foodName=="Chicken Dum Biryani (Hyderabadi)"){
			price=450.00;
			return price;
		}else if(foodName=="Mutton Dum Biryani"){
			price=650.00;
			return price;
		}else if(foodName=="Egg Biryani"){
			price=350.00;
			return price;
		}else if(foodName=="Fish Biryani"){
			price=550.00;
			return price;
		}else if(foodName=="Prawn Biryani"){
			price=680.00;
			return price;
		}else if(foodName=="Lucknowi Biryani"){
			price=480.00;
			return price;
		}else if(foodName=="Kolkata Biryani"){
			price=460.00;
			return price;
		}else if(foodName=="Ambur Biryani"){
			price=420.00;
			return price;
		}else if(foodName=="Malabar Chicken Biryani"){
			price=450.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}

	public static double search(String foodName,int quantity){
		double price = 0.0;

		if(foodName=="Chicken Kiev"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Beef Stroganoff"){
			price=950.00*quantity;
			return price;
		}else if(foodName=="Shepherd’s Pie (Lamb)"){
			price=780.00*quantity;
			return price;
		}else if(foodName=="Coquilles Saint-Jacques"){
			price=1500.00*quantity;
			return price;
		}else if(foodName=="Duck Confit"){
			price=1800.00*quantity;
			return price;
		}else if(foodName=="Turkey Roast"){
			price=2200.00*quantity;
			return price;
		}else if(foodName=="Spaghetti Carbonara (Pork)"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Spaghetti Bolognese"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Lasagna (Beef/Chicken)"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Chicken Alfredo"){
			price=580.00*quantity;
			return price;
		}else if(foodName=="Seafood Paella"){
			price=1200.00*quantity;
			return price;
		}else if(foodName=="Jambalaya"){
			price=850.00*quantity;
			return price;
		}else if(foodName=="Gumbo"){
			price=800.00*quantity;
			return price;
		}else if(foodName=="Kung Pao Chicken"){
			price=520.00*quantity;
			return price;
		}else if(foodName=="Chicken in Black Bean Sauce"){
			price=520.00*quantity;
			return price;
		}else if(foodName=="Sweet and Sour Chicken"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Chicken Thai Green Curry"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Massaman Lamb Curry"){
			price=850.00*quantity;
			return price;
		}else if(foodName=="Chicken Katsu"){
			price=620.00*quantity;
			return price;
		}else if(foodName=="Beef Teriyaki"){
			price=950.00*quantity;
			return price;
		}else if(foodName=="Pork Belly (Crispy)"){
			price=850.00*quantity;
			return price;
		}else if(foodName=="Szechuan Fish"){
			price=580.00*quantity;
			return price;
		}else if(foodName=="Chicken Quesadilla"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Chicken Enchiladas"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Fish Tacos"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Beef Burger (Double Cheese)"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Chicken Zinger Burger"){
			price=400.00*quantity;
			return price;
		}else if(foodName=="Pulled Pork Burger"){
			price=620.00*quantity;
			return price;
		}else if(foodName=="Egg Curry (Masala)"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Egg Bhurji"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Chicken Handi"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Mutton Handi"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Hyderabadi Chicken Curry"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Prawn Balchao"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Chicken Cafreal"){
			price=520.00*quantity;
			return price;
		}else if(foodName=="Xacuti (Chicken)"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Mutton Sukka"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Coorg Pandi Curry (Pork)"){
			price=750.00*quantity;
			return price;
		}else if(foodName=="Keema Matar"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Chicken Liver Masala"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Chicken Gizzard Fry"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Brain Masala (Bheja Fry)"){
			price=580.00*quantity;
			return price;
		}else if(foodName=="Chicken Saagwala"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Fish Tikka Masala"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Mixed Meat Mixed Sizzler"){
			price=1100.00*quantity;
			return price;
		}else if(foodName=="Veg Dum Biryani"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Chicken Dum Biryani (Hyderabadi)"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Mutton Dum Biryani"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Egg Biryani"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Fish Biryani"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Prawn Biryani"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Lucknowi Biryani"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Kolkata Biryani"){
			price=460.00*quantity;
			return price;
		}else if(foodName=="Ambur Biryani"){
			price=420.00*quantity;
			return price;
		}else if(foodName=="Malabar Chicken Biryani"){
			price=450.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
}
