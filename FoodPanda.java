class FoodPanda{
	public static double search(String foodName){
		double price = 0.0;

		if(foodName=="Flour Tortilla (per unit)"){
			price=40.00;
			return price;
		}else if(foodName=="Ciabatta Roll"){
			price=90.00;
			return price;
		}else if(foodName=="Baguette"){
			price=150.00;
			return price;
		}else if(foodName=="Challah"){
			price=200.00;
			return price;
		}else if(foodName=="Khubz (Arabic Bread)"){
			price=50.00;
			return price;
		}else if(foodName=="Gulab Jamun (2 pcs)"){
			price=100.00;
			return price;
		}else if(foodName=="Rasgulla (2 pcs)"){
			price=90.00;
			return price;
		}else if(foodName=="Rasmalai (2 pcs)"){
			price=140.00;
			return price;
		}else if(foodName=="Gajar Ka Halwa"){
			price=180.00;
			return price;
		}else if(foodName=="Moong Dal Halwa"){
			price=220.00;
			return price;
		}else if(foodName=="Kheer"){
			price=120.00;
			return price;
		}else if(foodName=="Shahi Tukda"){
			price=180.00;
			return price;
		}else if(foodName=="Jalebi with Rabri"){
			price=250.00;
			return price;
		}else if(foodName=="Phirni"){
			price=150.00;
			return price;
		}else if(foodName=="Ladoo (Besan/Motichoor)"){
			price=60.00;
			return price;
		}else if(foodName=="Kaju Katli (250g)"){
			price=350.00;
			return price;
		}else if(foodName=="Mysore Pak"){
			price=120.00;
			return price;
		}else if(foodName=="Payasam"){
			price=140.00;
			return price;
		}else if(foodName=="Puran Poli (Sweet)"){
			price=100.00;
			return price;
		}else if(foodName=="Double Ka Meetha"){
			price=180.00;
			return price;
		}else if(foodName=="Malpua"){
			price=150.00;
			return price;
		}else if(foodName=="New York Cheesecake"){
			price=450.00;
			return price;
		}else if(foodName=="Chocolate Brownie (Sizzling)"){
			price=350.00;
			return price;
		}else if(foodName=="Tiramisu"){
			price=550.00;
			return price;
		}else if(foodName=="Apple Pie"){
			price=320.00;
			return price;
		}else if(foodName=="Crème Brûlée"){
			price=480.00;
			return price;
		}else if(foodName=="Panna Cotta"){
			price=380.00;
			return price;
		}else if(foodName=="Chocolate Mousse"){
			price=320.00;
			return price;
		}else if(foodName=="Banoffee Pie"){
			price=420.00;
			return price;
		}else if(foodName=="Red Velvet Cupcake"){
			price=150.00;
			return price;
		}else if(foodName=="Macarons (Assorted 3)"){
			price=250.00;
			return price;
		}else if(foodName=="Baklava (Assorted 2)"){
			price=350.00;
			return price;
		}else if(foodName=="Gelato (Double Scoop)"){
			price=280.00;
			return price;
		}else if(foodName=="Fruit Salad with Ice Cream"){
			price=220.00;
			return price;
		}else if(foodName=="Death by Chocolate"){
			price=450.00;
			return price;
		}else if(foodName=="Hot Fudge Sundae"){
			price=320.00;
			return price;
		}else if(foodName=="Molten Lava Cake"){
			price=380.00;
			return price;
		}else if(foodName=="Sticky Toffee Pudding"){
			price=420.00;
			return price;
		}else if(foodName=="Pavlova"){
			price=450.00;
			return price;
		}else if(foodName=="Profiteroles"){
			price=380.00;
			return price;
		}else if(foodName=="Cannoli"){
			price=350.00;
			return price;
		}else if(foodName=="Soufflé (Chocolate)"){
			price=550.00;
			return price;
		}else if(foodName=="Peach Cobbler"){
			price=350.00;
			return price;
		}else if(foodName=="Baked Alaska"){
			price=750.00;
			return price;
		}else if(foodName=="Eclairs"){
			price=180.00;
			return price;
		}else if(foodName=="Basundi"){
			price=180.00;
			return price;
		}else if(foodName=="Shrikhand"){
			price=120.00;
			return price;
		}else if(foodName=="Sandesh"){
			price=100.00;
			return price;
		}else if(foodName=="Mishti Doi"){
			price=110.00;
			return price;
		}else if(foodName=="Cham Cham"){
			price=120.00;
			return price;
		}else if(foodName=="Petha"){
			price=80.00;
			return price;
		}else if(foodName=="Churro with Chocolate"){
			price=280.00;
			return price;
		}else if(foodName=="Donuts (Glazed)"){
			price=120.00;
			return price;
		}else if(foodName=="Kulfi (Malai/Pista)"){
			price=120.00;
			return price;
		}else if(foodName=="Mango Sticky Rice"){
			price=380.00;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}

	public static double search(String foodName,int quantity){
		double price = 0.0;

		if(foodName=="Flour Tortilla (per unit)"){
			price=40.00*quantity;
			return price;
		}else if(foodName=="Ciabatta Roll"){
			price=90.00*quantity;
			return price;
		}else if(foodName=="Baguette"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Challah"){
			price=200.00*quantity;
			return price;
		}else if(foodName=="Khubz (Arabic Bread)"){
			price=50.00*quantity;
			return price;
		}else if(foodName=="Gulab Jamun (2 pcs)"){
			price=100.00*quantity;
			return price;
		}else if(foodName=="Rasgulla (2 pcs)"){
			price=90.00*quantity;
			return price;
		}else if(foodName=="Rasmalai (2 pcs)"){
			price=140.00*quantity;
			return price;
		}else if(foodName=="Gajar Ka Halwa"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Moong Dal Halwa"){
			price=220.00*quantity;
			return price;
		}else if(foodName=="Kheer"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Shahi Tukda"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Jalebi with Rabri"){
			price=250.00*quantity;
			return price;
		}else if(foodName=="Phirni"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Ladoo (Besan/Motichoor)"){
			price=60.00*quantity;
			return price;
		}else if(foodName=="Kaju Katli (250g)"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Mysore Pak"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Payasam"){
			price=140.00*quantity;
			return price;
		}else if(foodName=="Puran Poli (Sweet)"){
			price=100.00*quantity;
			return price;
		}else if(foodName=="Double Ka Meetha"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Malpua"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="New York Cheesecake"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Chocolate Brownie (Sizzling)"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Tiramisu"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Apple Pie"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Crème Brûlée"){
			price=480.00*quantity;
			return price;
		}else if(foodName=="Panna Cotta"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Chocolate Mousse"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Banoffee Pie"){
			price=420.00*quantity;
			return price;
		}else if(foodName=="Red Velvet Cupcake"){
			price=150.00*quantity;
			return price;
		}else if(foodName=="Macarons (Assorted 3)"){
			price=250.00*quantity;
			return price;
		}else if(foodName=="Baklava (Assorted 2)"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Gelato (Double Scoop)"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Fruit Salad with Ice Cream"){
			price=220.00*quantity;
			return price;
		}else if(foodName=="Death by Chocolate"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Hot Fudge Sundae"){
			price=320.00*quantity;
			return price;
		}else if(foodName=="Molten Lava Cake"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Sticky Toffee Pudding"){
			price=420.00*quantity;
			return price;
		}else if(foodName=="Pavlova"){
			price=450.00*quantity;
			return price;
		}else if(foodName=="Profiteroles"){
			price=380.00*quantity;
			return price;
		}else if(foodName=="Cannoli"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Soufflé (Chocolate)"){
			price=550.00*quantity;
			return price;
		}else if(foodName=="Peach Cobbler"){
			price=350.00*quantity;
			return price;
		}else if(foodName=="Baked Alaska"){
			price=750.00*quantity;
			return price;
		}else if(foodName=="Eclairs"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Basundi"){
			price=180.00*quantity;
			return price;
		}else if(foodName=="Shrikhand"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Sandesh"){
			price=100.00*quantity;
			return price;
		}else if(foodName=="Mishti Doi"){
			price=110.00*quantity;
			return price;
		}else if(foodName=="Cham Cham"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Petha"){
			price=80.00*quantity;
			return price;
		}else if(foodName=="Churro with Chocolate"){
			price=280.00*quantity;
			return price;
		}else if(foodName=="Donuts (Glazed)"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Kulfi (Malai/Pista)"){
			price=120.00*quantity;
			return price;
		}else if(foodName=="Mango Sticky Rice"){
			price=380.00*quantity;
			return price;
		}else{
			System.out.println("No match found");
		}
		return price;
	}
}
