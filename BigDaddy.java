class BigDaddy {
    int licenseNumber;
    String shipName;
    double entryFee;
    Cassino cassino;
	
	public BigDaddy(int licenseNumber, String shipName, double entryFee, Cassino cassino){
		this.licenseNumber = licenseNumber;
		this.shipName = shipName;
		this.entryFee = entryFee;
		this.cassino = cassino;
	}

    public void getBigDaddyDetails() {
        System.out.println("License No: " + licenseNumber);
        System.out.println("Vessel Name: " + shipName);
        System.out.println("Entry Fee: ₹" + entryFee);
        System.out.println("--- Casino Operations ---");
        this.cassino.getCassinoDetails();
        System.out.println("================================");
    }
}