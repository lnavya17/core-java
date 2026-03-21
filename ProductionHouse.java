class ProductionHouse {
    int houseId;
    String houseName;
    String founder;
    Movie movie;
	
	public ProductionHouse(int houseId,String houseName, String founder, Movie movie){
		this.houseId = houseId;
		this.houseName = houseName;
		this.founder = founder;
		this.movie = movie;
	}

    public void getProductionHouseDetails() {
        System.out.println("House ID: " + houseId);
        System.out.println("Production House: " + houseName);
        System.out.println("Founder: " + founder);
        System.out.println("--- Current Release ---");
        this.movie.getMovieDetails();
        System.out.println("================================");
    }
}