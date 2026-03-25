class Telivision{
	private String channelNames[] = new String[17];
	int index;
	
	public boolean addChannel(String channel){
		boolean isChannelAdded =false;
		if(channel != null && !channel.isEmpty()){
			channelNames[index] = channel;
			index++;
			isChannelAdded = true;
		}else{
			System.out.println("Channel name is not valid");
		}
		return isChannelAdded;
	}
	
	public void getChannel(){
		for(String channel:channelNames){
			System.out.println(channel);
		}
	}
}