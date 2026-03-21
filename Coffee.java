class Coffee {
    String blendName;
    String cupSize;
    double price;
	
	public Coffee(String blendName, String cupSize, double price){
		this.blendName = blendName;
		this.cupSize = cupSize; 
		this.price = price;
	}

    public void getCoffeeDetails() {
        System.out.println("Coffee Blend: " + blendName);
        System.out.println("Size: " + cupSize);
        System.out.println("Price: ₹" + price);
    }
}