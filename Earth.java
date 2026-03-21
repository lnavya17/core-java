class Earth {
    double circumferenceInKm;
    long population;
    String atmosphereType;
	
	public Earth(double circumferenceInKm, long population, String atmosphereType){
		this.circumferenceInKm = circumferenceInKm;
		this.population = population;
		this.atmosphereType = atmosphereType;
	}

    public void getEarthDetails() {
        System.out.println("Circumference: " + circumferenceInKm + " km");
        System.out.println("Current Population: " + population);
        System.out.println("Atmosphere: " + atmosphereType);
    }
}