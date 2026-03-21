class Mall {
    int mallId;
    String mallName;
    String location;
    Shop shop;
	
	public Mall(int mallId, String mallName, String location, Shop shop){
		this.mallId = mallId;
		this.mallName = mallName;
		this.location = location;
		this.shop = shop;
	}

    public void getMallDetails() {
        System.out.println("Mall ID: " + mallId);
        System.out.println("Mall Name: " + mallName);
        System.out.println("City: " + location);
        System.out.println("--- Current Featured Shop ---");
        this.shop.getShopDetails();
        
    }
}