class Tv {
    int tvId;
    String brand;
    String displayType;
    Channel channel;

    public void getTvDetails() {
        System.out.println("TV ID: " + tvId);
        System.out.println("Brand: " + brand);
        System.out.println("Display: " + displayType);
        System.out.println("--- Currently Playing ---");
        this.channel.getChannelDetails();
        System.out.println("================================");
    }
}