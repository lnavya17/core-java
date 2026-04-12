class FoodStreet {
    int streetId;
    Stall stall;

    FoodStreet() {}

    FoodStreet(int streetId, Stall stall) {
        System.out.println("Constructor is started");
        this.streetId = streetId;
        this.stall = stall;
        System.out.println("Constructor is ended");
    }

    public boolean addStall(Stall stall) {
        boolean isStallAdded = false;
        System.out.println("Add Stall Method started:");
        this.stall = stall;
        isStallAdded = true;
        System.out.println("Add Stall Method ended:");
        return isStallAdded;
    }

    public void getStall() {
        System.out.println("Stall info:");
        System.out.println("Stall Name: " + stall.stallName);
        System.out.println("Food Type: " + stall.foodType);
        System.out.println("Special Item: " + stall.specialItem);
        System.out.println("Price Range: " + stall.priceRange);
        System.out.println("Rating: " + stall.rating);
        System.out.println("Is Veg: " + stall.isVeg);
    }
}