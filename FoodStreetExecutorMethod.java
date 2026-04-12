class FoodStreetExecutorMethod {
    public static void main(String[] args) {

        Stall stall = new Stall();
        stall.stallName = "Spicy Bites";
        stall.foodType = "Street Food";
        stall.specialItem = "Pani Puri";
        stall.priceRange = "50-150";
        stall.rating = 4.5;
        stall.isVeg = true;

        FoodStreet foodStreet = new FoodStreet();
        foodStreet.addStall(stall);

        foodStreet.getStall();
    }
}