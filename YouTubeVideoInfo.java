class YouTubeVideoInfo {
	private int id;
	private String title;
	private String channelName;
	private int views;
	private int likes;
	private String uploadDate;
	private String category;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setTitle(String title){
		this.title = title;
	}
	
	public String getTitle(){
		return this.title;
	}

	public void setChannelName(String channelName){
		this.channelName = channelName;
	}
	
	public String getChannelName(){
		return this.channelName;
	}

	public void setViews(int views){
		this.views = views;
	}
	
	public int getViews(){
		return this.views;
	}

	public void setLikes(int likes){
		this.likes = likes;
	}
	
	public int getLikes(){
		return this.likes;
	}

	public void setUploadDate(String uploadDate){
		this.uploadDate = uploadDate;
	}
	
	public String getUploadDate(){
		return this.uploadDate;
	}

	public void setCategory(String category){
		this.category = category;
	}
	
	public String getCategory(){
		return this.category;
	}
}