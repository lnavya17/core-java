class Dominos{
	public static double search(String foodName){
		double price = 0.0;
		if(foodName=="Matar Paneer"){
			price=340.00;
			return price;
		}else if(foodName=="Paneer Bhurji"){
			price=320.00;
			return price;
		}else if(foodName=="Malai Kofta"){
			price=420.00;
			return price;
		}else if(foodName=="Dal Makhani"){
			price=350.00;
			return price;
		}else if(foodName=="Dal Tadka"){
			price=250.00;
			return price;
		}else if(foodName=="Dal Fry"){
			price=220.00;
			return price;
		}else if(foodName=="Panchmel Dal"){
			price=280.00;
			return price;
		}else if(foodName=="Baingan Bharta"){
			price=285.00;
			return price;
		}else if(foodName=="Aloo Gobi"){
			price=240.00;
			return price;
		}else if(foodName=="Jeera Aloo"){
			price=200.00;
			return price;
		}else if(foodName=="Dum Aloo"){
			price=350.00;
			return price;
		}else if(foodName=="Bhindi Do Pyaza"){
			price=280.00;
			return price;
		}else if(foodName=="Mix Vegetable Curry"){
			price=300.00;
			return price;
		}else if(foodName=="Navratan Korma"){
			price=450.00;
			return price;
		}else if(foodName=="Methi Matar Malai"){
			price=380.00;
			return price;
		}else if(foodName=="Chana Masala"){
			price=260.00;
			return price;
		}else if(foodName=="Rajma Masala"){
			price=280.00;
			return price;
		}else if(foodName=="Black Eyed Peas Curry"){
			price=240.00;
			return price;
		}else if(foodName=="Mushroom Masala"){
			price=360.00;
			return price;
		}else if(foodName=="Matar Mushroom"){
			price=340.00;
			return price;
		}else if(foodName=="Kadai Vegetable"){
			price=320.00;
			return price;
		}else if(foodName=="Veg Jalfrezi"){
			price=330.00;
			return price;
		}else if(foodName=="Gobi Musallam"){
			price=480.00;
			return price;
		}else if(foodName=="Veg Kofta Curry"){
			price=350.00;
			return price;
		}else if(foodName=="Sarson Ka Saag"){
			price=320.00;
			return price;
		}else if(foodName=="Sev Tamatar Sabzi"){
			price=220.00;
			return price;
		}else if(foodName=="Gatte Ki Sabzi"){
			price=260.00;
			return price;
		}else if(foodName=="Ker Sangri"){
			price=450.00;
			return price;
		}else if(foodName=="Undhiyu"){
			price=400.00;
			return price;
		}else if(foodName=="Eggplant Curry"){
			price=320.00;
			return price;
		}else if(foodName=="Avial"){
			price=280.00;
			return price;
		}else if(foodName=="Thoriyan"){
			price=220.00;
			return price;
		}else if(foodName=="Bisi Bele Bath"){
			price=180.00;
			return price;
		}else if(foodName=="Veg Thai Green Curry"){
			price=550.00;
			return price;
		}else if(foodName=="Veg Thai Red Curry"){
			price=555.00;
			return price;
		}else if(foodName=="Massaman Curry"){
			price=580.00;
			return price;
		}else if(foodName=="Mapo Tofu"){
			price=480.00;
			return price;
		}else if(foodName=="Stir Fried Greens"){
			price=350.00;
			return price;
		}else if(foodName=="Vegetable Au Gratin"){
			price=450.00;
			return price;
		}else if(foodName=="Ratatouille"){
			price=520.00;
			return price;
		}else if(foodName=="Eggplant Parmesan"){
			price=580.00;
			return price;
		}else if(foodName=="Stuffed Bell Peppers"){
			price=420.00;
			return price;
		}else if(foodName=="Lentil Shepherd's Pie"){
			price=480.00;
			return price;
		}else if(foodName=="Spinach & Ricotta Cannelloni"){
			price=550.00;
			return price;
		}else if(foodName=="Veg Lasagna"){
			price=520.00;
			return price;
		}else if(foodName=="Margarita Pizza"){
			price=450.00;
			return price;
		}else if(foodName=="Farmhouse Veggie Pizza"){
			price=550.00;
			return price;
		}else if(foodName=="Mushroom Risotto"){
			price=650.00;
			return price;
		}else if(foodName=="Penne Arrabbiata"){
			price=480.00;
			return price;
		}else if(foodName=="Fettuccine Alfredo"){
			price=520.00;
			return price;
		}else if(foodName=="Spaghetti Aglio e Olio"){
			price=450.00;
			return price;
		}else if(foodName=="Pesto Pasta"){
			price=580.00;
			return price;
		}else if(foodName=="Mac and Cheese"){
			price=420.00;
			return price;
		}else if(foodName=="Gnocchi (Sage Butter)"){
			price=620.00;
			return price;
		}else if(foodName=="Veg Burger (Classic)"){
			price=280.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	public static double search(String foodName,int quantity){
		double price = 0.0;
		if(foodName=="Matar Paneer"){
			price= 340.00*quantity;
			return price;
		}else if(foodName=="Paneer Bhurji"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Malai Kofta"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Dal Makhani"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Dal Tadka"){
			price= 250.00*quantity;
			return price;
		}else if(foodName=="Dal Fry"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Panchmel Dal"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Baingan Bharta"){
			price= 285.00*quantity;
			return price;
		}else if(foodName=="Aloo Gobi"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Jeera Aloo"){
			price= 200.00*quantity;
			return price;
		}else if(foodName=="Dum Aloo"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Bhindi Do Pyaza"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Mix Vegetable Curry"){
			price= 300.00*quantity;
			return price;
		}else if(foodName=="Navratan Korma"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Methi Matar Malai"){
			price= 380.00*quantity;
			return price;
		}else if(foodName=="Chana Masala"){
			price= 260.00*quantity;
			return price;
		}else if(foodName=="Rajma Masala"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Black Eyed Peas Curry"){
			price= 240.00*quantity;
			return price;
		}else if(foodName=="Mushroom Masala"){
			price= 360.00*quantity;
			return price;
		}else if(foodName=="Matar Mushroom"){
			price= 340.00*quantity;
			return price;
		}else if(foodName=="Kadai Vegetable"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Veg Jalfrezi"){
			price= 330.00*quantity;
			return price;
		}else if(foodName=="Gobi Musallam"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Veg Kofta Curry"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Sarson Ka Saag"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Sev Tamatar Sabzi"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Gatte Ki Sabzi"){
			price= 260.00*quantity;
			return price;
		}else if(foodName=="Ker Sangri"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Undhiyu"){
			price= 400.00*quantity;
			return price;
		}else if(foodName=="Eggplant Curry"){
			price= 320.00*quantity;
			return price;
		}else if(foodName=="Avial"){
			price= 280.00*quantity;
			return price;
		}else if(foodName=="Thoriyan"){
			price= 220.00*quantity;
			return price;
		}else if(foodName=="Bisi Bele Bath"){
			price=180.00 *quantity;
			return price;
		}else if(foodName=="Veg Thai Green Curry"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Veg Thai Red Curry"){
			price= 555.00*quantity;
			return price;
		}else if(foodName=="Massaman Curry"){
			price= 580.00*quantity;
			return price;
		}else if(foodName=="Mapo Tofu"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Stir Fried Greens"){
			price= 350.00*quantity;
			return price;
		}else if(foodName=="Vegetable Au Gratin"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Ratatouille"){
			price= 520.00*quantity;
			return price;
		}else if(foodName=="Eggplant Parmesan"){
			price= 580.00*quantity;
			return price;
		}else if(foodName=="Stuffed Bell Peppers"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Lentil Shepherd's Pie"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Spinach & Ricotta Cannelloni"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Veg Lasagna"){
			price= 520.00*quantity;
			return price;
		}else if(foodName=="Margarita Pizza"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Farmhouse Veggie Pizza"){
			price= 550.00*quantity;
			return price;
		}else if(foodName=="Mushroom Risotto"){
			price= 650.00*quantity;
			return price;
		}else if(foodName=="Penne Arrabbiata"){
			price= 480.00*quantity;
			return price;
		}else if(foodName=="Fettuccine Alfredo"){
			price= 520.00*quantity;
			return price;
		}else if(foodName=="Spaghetti Aglio e Olio"){
			price= 450.00*quantity;
			return price;
		}else if(foodName=="Pesto Pasta"){
			price= 580.00*quantity;
			return price;
		}else if(foodName=="Mac and Cheese"){
			price= 420.00*quantity;
			return price;
		}else if(foodName=="Gnocchi (Sage Butter)"){
			price= 620.00*quantity;
			return price;
		}else if(foodName=="Veg Burger (Classic)"){
			price=280.00 *quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
	
}