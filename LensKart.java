class LensKart {
    int productId;
    String brandName;
    double price;
    Frame frame;
	
	public LensKart(int productId, String brandName, double price, Frame frame){
		this.productId = productId;
		this.brandName = brandName;
		this.price = price;
		this.frame = frame;
	}

    public void getLensKartDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Brand: " + brandName);
        System.out.println("Price: ₹" + price);
        System.out.println("--- Frame Specifications ---");
        this.frame.getFrameDetails();
        System.out.println("================================");
    }
}