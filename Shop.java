class Shop {
    String shopName;
    String category;
    int floorNumber;
	
	public Shop(String shopName, String category, int floorNumber){
		this.shopName = shopName;
		this.category = category;
		this.floorNumber = floorNumber;
	}

    public void getShopDetails() {
        System.out.println("Shop Name: " + shopName);
        System.out.println("Category: " + category);
        System.out.println("Location: Floor " + floorNumber);
    }
}