class Universe {
    int galaxyCount;
    String universeAge;
    String expansionRate;
    Earth earth;
	
	public Universe(int galaxyCount, String universeAge, String expansionRate, Earth earth){
		this.galaxyCount = galaxyCount;
		this.universeAge = universeAge;
		this.expansionRate = expansionRate;
		this.earth = earth;
	}

    public void getUniverseDetails() {
        System.out.println("Age of Universe: " + universeAge);
        System.out.println("Galaxy Count: " + galaxyCount + " Billion");
        System.out.println("Expansion Rate: " + expansionRate);
        System.out.println("--- Notable Planet Profile ---");
        this.earth.getEarthDetails();
        System.out.println("================================");
    }
}