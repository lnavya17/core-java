class Museum {
    int museumId;
    String museumName;
    String securityLevel;
    Diamond diamond;
	
	public Museum(int museumId, String museumName, String securityLevel, Diamond diamond){
		this.museumId = museumId;
		this.museumName = museumName;
		this.securityLevel = securityLevel;
		this.diamond = diamond;
	}

    public void getMuseumDetails() {
        System.out.println("Museum ID: " + museumId);
        System.out.println("Museum Name: " + museumName);
        System.out.println("Security: " + securityLevel);
        System.out.println("--- High-Value Exhibit ---");
        this.diamond.getDiamondDetails();
        System.out.println("================================");
    }
}