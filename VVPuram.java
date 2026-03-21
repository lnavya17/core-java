class VVPuram {
    int streetCode;
    String localityName;
    String peakHours;
    FoodStreet foodStreet;
	
	public VVPuram(int streetCode, String localityName, String peakHours, FoodStreet foodStreet){
		this.streetCode = streetCode;
		this.localityName = localityName;
		this.peakHours = peakHours;
		this.foodStreet = foodStreet;
	}

    public void getVVPuramDetails() {
        System.out.println("Street Code: " + streetCode);
        System.out.println("Locality: " + localityName);
        System.out.println("Best Time to Visit: " + peakHours);
        System.out.println("--- Street Highlights ---");
        this.foodStreet.getStreetDetails();
        System.out.println("================================");
    }
}