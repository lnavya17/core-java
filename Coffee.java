class Coffee { 
	String brand; 
	int price;

    Coffee() {
		System.out.println("Default Constructor is invoked.");
	}

    Coffee(String brand, int price) {
        this.brand = brand;
        this.price = price;
		System.out.println("Brand:"+brand+"   Price:"+brand);
    }
	

}