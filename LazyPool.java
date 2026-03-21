class LazyPool {
    double depthInFeet;
    String waterTemperature;
    boolean lifeGuardPresent;
	
	public LazyPool(double depthInFeet, String waterTemperature, boolean lifeGuardPresent){
		this.depthInFeet = depthInFeet;
		this.waterTemperature = waterTemperature;
		this.lifeGuardPresent = lifeGuardPresent;
	}

    public void getPoolDetails() {
        System.out.println("Pool Depth: " + depthInFeet + " ft");
        System.out.println("Water Temp: " + waterTemperature);
        System.out.println("Safety: " + (lifeGuardPresent ? "Guard on duty" : "No Guard"));
    }
}