class Channel {
    String channelName;
    String genre; 
    double frequency;
	
	public Channel(String channelName, String genre, double frequency){
		this.channelName = channelName;
		this.genre = genre;
		this.frequency = frequency;
	}

    public void getChannelDetails() {
        System.out.println("Channel Name: " + channelName);
        System.out.println("Genre: " + genre);
        System.out.println("Frequency: " + frequency + " MHz");
    }
}