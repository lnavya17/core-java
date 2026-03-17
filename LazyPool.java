class LazyPool {
    double depthInFeet;
    String waterTemperature;
    boolean lifeGuardPresent;

    public void getPoolDetails() {
        System.out.println("Pool Depth: " + depthInFeet + " ft");
        System.out.println("Water Temp: " + waterTemperature);
        System.out.println("Safety: " + (lifeGuardPresent ? "Guard on duty" : "No Guard"));
    }
}