class PlayStore {
    int storeId;
    String category; 
    double rating;
    Application application;
	
	public PlayStore(int storeId, String category, double rating, Application application){
		this.storeId = storeId;
		this.category = category;
		this.rating = rating;
		this.application = application;
	}

    public void getPlayStoreDetails() {
        System.out.println("Store ID: " + storeId);
        System.out.println("Section: " + category);
        System.out.println("Global Rating: " + rating + "/5.0");
        System.out.println("--- App in Spotlight ---");
        this.application.getAppDetails();
        System.out.println("================================");
    }
}