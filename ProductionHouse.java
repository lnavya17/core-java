class ProductionHouse {
    int houseId;
    String houseName;
    String founder;
    Movie movie;

    public void getProductionHouseDetails() {
        System.out.println("House ID: " + houseId);
        System.out.println("Production House: " + houseName);
        System.out.println("Founder: " + founder);
        System.out.println("--- Current Release ---");
        this.movie.getMovieDetails();
        System.out.println("================================");
    }
}