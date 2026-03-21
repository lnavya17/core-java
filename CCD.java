class CCD {
    int outletId;
    String location;
    boolean providesWiFi;
    Coffee coffee;
	
	public CCD(int outletId, String location, boolean providesWiFi, Coffee coffee){
		this.outletId = outletId;
		this.location = location;
		this.providesWiFi = providesWiFi;
		this.coffee = coffee;
	}

    public void getCCDDetails() {
        System.out.println("Outlet ID: " + outletId);
        System.out.println("Location: " + location);
        System.out.println("WiFi Available: " + (providesWiFi ? "Yes" : "No"));
        System.out.println("--- Current Order ---");
        this.coffee.getCoffeeDetails();
        System.out.println("================================");
    }
}