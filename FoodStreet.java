class FoodStreet {
    String famousDish;
    String crowdLevel; 
    boolean isVegetarianOnly;

    public void getStreetDetails() {
        System.out.println("Must Try: " + famousDish);
        System.out.println("Current Crowd: " + crowdLevel);
        System.out.println("Pure Veg: " + (isVegetarianOnly ? "Yes" : "No"));
    }
}