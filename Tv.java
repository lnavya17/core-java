class Tv {
    int tvId;
    String brand;
    String displayType;
    Channel channel;
	
	public Tv(int tvId, String brand, String displayType, Channel channel){
		this.tvId = tvId;
		this.brand = brand;
		this.displayType = displayType;
		this.channel = channel;
	}

    public void getTvDetails() {
        System.out.println("TV ID: " + tvId);
        System.out.println("Brand: " + brand);
        System.out.println("Display: " + displayType);
        System.out.println("--- Currently Playing ---");
        this.channel.getChannelDetails();
        System.out.println("================================");
    }
}