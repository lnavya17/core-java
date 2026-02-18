class EatSure{
	public static double search(String foodName){
		double price = 0.0;
		if(foodName=="Paneer Zinger Burger"){
			price=350.00;
			return price;
		}else if(foodName=="Veg Quesadilla"){
			price=380.00;
			return price;
		}else if(foodName=="Veg Enchiladas"){
			price=420.00;
			return price;
		}else if(foodName=="Tacos (Soft Shell Veg)"){
			price=350.00;
			return price;
		}else if(foodName=="Burrito Bowl (Veg)"){
			price=450.00;
			return price;
		}else if(foodName=="Falafel Platter"){
			price=550.00;
			return price;
		}else if(foodName=="Shahi Tukda (Savory version)"){
			price=320.00;
			return price;
		}else if(foodName=="Veg Khow Suey"){
			price=580.00;
			return price;
		}else if(foodName=="Laksa (Veg)"){
			price=520.00;
			return price;
		}else if(foodName=="Buddha Bowl"){
			price=550.00;
			return price;
		}else if(foodName=="Jackfruit Masala (Kathal)"){
			price=380.00;
			return price;
		}else if(foodName=="Yam Fry (Chenna)"){
			price=240.00;
			return price;
		}else if(foodName=="Pumpkin Erissery"){
			price=260.00;
			return price;
		}else if(foodName=="Kootu Curry"){
			price=280.00;
			return price;
		}else if(foodName=="Kurma (Veg South)"){
			price=250.00;
			return price;
		}else if(foodName=="Bharli Vangi"){
			price=280.00;
			return price;
		}else if(foodName=="Pithla Bhakri"){
			price=180.00;
			return price;
		}else if(foodName=="Kadhi Pakora"){
			price=220.00;
			return price;
		}else if(foodName=="Soya Chaap Masala"){
			price=320.00;
			return price;
		}else if(foodName=="Tofu Stir Fry"){
			price=380.00;
			return price;
		}else if(foodName=="Butter Chicken"){
			price=480.00;
			return price;
		}else if(foodName=="Chicken Tikka Masala"){
			price=460.00;
			return price;
		}else if(foodName=="Kadai Chicken"){
			price=450.00;
			return price;
		}else if(foodName=="Chicken Curry (Home Style)"){
			price=380.00;
			return price;
		}else if(foodName=="Chicken Do Pyaza"){
			price=440.00;
			return price;
		}else if(foodName=="Chicken Korma"){
			price=480.00;
			return price;
		}else if(foodName=="Chicken Chettinad"){
			price=450.00;
			return price;
		}else if(foodName=="Chicken Stew (Kerala)"){
			price=420.00;
			return price;
		}else if(foodName=="Chicken Roast"){
			price=400.00;
			return price;
		}else if(foodName=="Mutton Rogan Josh"){
			price=650.00;
			return price;
		}else if(foodName=="Mutton Rara"){
			price=680.00;
			return price;
		}else if(foodName=="Laal Maas"){
			price=700.00;
			return price;
		}else if(foodName=="Bhuna Gosht"){
			price=680.00;
			return price;
		}else if(foodName=="Mutton Korma"){
			price=720.00;
			return price;
		}else if(foodName=="Railway Mutton Curry"){
			price=650.00;
			return price;
		}else if(foodName=="Kosha Mangsho"){
			price=680.00;
			return price;
		}else if(foodName=="Nihari"){
			price=750.00;
			return price;
		}else if(foodName=="Paya Curry"){
			price=600.00;
			return price;
		}else if(foodName=="Fish Curry (Bengali Style)"){
			price=480.00;
			return price;
		}else if(foodName=="Goan Fish Curry"){
			price=550.00;
			return price;
		}else if(foodName=="Malabar Fish Curry"){
			price=520.00;
			return price;
		}else if(foodName=="Fish Moilee"){
			price=580.00;
			return price;
		}else if(foodName=="Prawn Masala"){
			price=650.00;
			return price;
		}else if(foodName=="Prawn Ghee Roast"){
			price=750.00;
			return price;
		}else if(foodName=="Butter Garlic Crab"){
			price=950.00;
			return price;
		}else if(foodName=="Lobster Thermidor"){
			price=2500.00;
			return price;
		}else if(foodName=="Grilled Salmon"){
			price=1800.00;
			return price;
		}else if(foodName=="Fish and Chips"){
			price=550.00;
			return price;
		}else if(foodName=="Roast Chicken (Half)"){
			price=550.00;
			return price;
		}else if(foodName=="Chicken Steak"){
			price=600.00;
			return price;
		}else if(foodName=="Grilled Lamb Chops"){
			price=1200.00;
			return price;
		}else if(foodName=="Beef Steak (Ribeye)"){
			price=1500.00;
			return price;
		}else if(foodName=="Pork Ribs (BBQ)"){
			price=1100.00;
			return price;
		}else if(foodName=="Chicken Parmigiana"){
			price=650.00;
			return price;
		}else if(foodName=="Chicken Piccata"){
			price=620.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}

	public static double search(String foodName,int quantity){
		double price = 0.0;
		if(foodName=="Paneer Zinger Burger"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Veg Quesadilla"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Veg Enchiladas"){
			price=420.00*quantity;
			return price;
		}else if(foodName=="Tacos (Soft Shell Veg)"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Burrito Bowl (Veg)"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Falafel Platter"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Shahi Tukda (Savory version)"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Veg Khow Suey"){
			price=580.00*quantity;
			return price;
		}else if(foodName=="Laksa (Veg)"){
			price=520.00*quantity;
			return price;
		}else if(foodName=="Buddha Bowl"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Jackfruit Masala (Kathal)"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Yam Fry (Chenna)"){
			price=240.00*quantity;
			return price;
		}else if(foodName=="Pumpkin Erissery"){
			price=260.00*quantity;
			return price;
		}else if(foodName=="Kootu Curry"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Kurma (Veg South)"){
			price=250.00*quantity;
			return price;
		}else if(foodName=="Bharli Vangi"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Pithla Bhakri"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Kadhi Pakora"){
			price=220.00*quantity;
			return price;
		}else if(foodName=="Soya Chaap Masala"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Tofu Stir Fry"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Butter Chicken"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Chicken Tikka Masala"){
			price=460.00*quantity;
			return price;
		}else if(foodName=="Kadai Chicken"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Chicken Curry (Home Style)"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Chicken Do Pyaza"){
			price=440.00*quantity;
			return price;
		}else if(foodName=="Chicken Korma"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Chicken Chettinad"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Chicken Stew (Kerala)"){
			price=420.00*quantity;
			return price;
		}else if(foodName=="Chicken Roast"){
			price=400.00*quantity;
			return price;
		}else if(foodName=="Mutton Rogan Josh"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Mutton Rara"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Laal Maas"){
			price=700.00*quantity;
			return price;
		}else if(foodName=="Bhuna Gosht"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Mutton Korma"){
			price=720.00*quantity;
			return price;
		}else if(foodName=="Railway Mutton Curry"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Kosha Mangsho"){
			price=680.00*quantity;
			return price;
		}else if(foodName=="Nihari"){
			price=750.00*quantity;
			return price;
		}else if(foodName=="Paya Curry"){
			price=600.00*quantity;
			return price;
		}else if(foodName=="Fish Curry (Bengali Style)"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Goan Fish Curry"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Malabar Fish Curry"){
			price=520.00*quantity;
			return price;
		}else if(foodName=="Fish Moilee"){
			price=580.00*quantity;
			return price;
		}else if(foodName=="Prawn Masala"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Prawn Ghee Roast"){
			price=750.00*quantity;
			return price;
		}else if(foodName=="Butter Garlic Crab"){
			price=950.00*quantity;
			return price;
		}else if(foodName=="Lobster Thermidor"){
			price=2500.00*quantity;
			return price;
		}else if(foodName=="Grilled Salmon"){
			price=1800.00*quantity;
			return price;
		}else if(foodName=="Fish and Chips"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Roast Chicken (Half)"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Chicken Steak"){
			price=600.00*quantity;
			return price;
		}else if(foodName=="Grilled Lamb Chops"){
			price=1200.00*quantity;
			return price;
		}else if(foodName=="Beef Steak (Ribeye)"){
			price=1500.00*quantity;
			return price;
		}else if(foodName=="Pork Ribs (BBQ)"){
			price=1100.00*quantity;
			return price;
		}else if(foodName=="Chicken Parmigiana"){
			price=650.00*quantity;
			return price;
		}else if(foodName=="Chicken Piccata"){
			price=620.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
}
