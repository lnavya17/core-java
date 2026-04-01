class GameInfo {
	private int id;
	private String name;
	private String genre;
	private String platform;
	private String developer;
	private String releaseDate;
	private String rating;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return this.name;
	}

	public void setGenre(String genre){
		this.genre = genre;
	}
	
	public String getGenre(){
		return this.genre;
	}

	public void setPlatform(String platform){
		this.platform = platform;
	}
	
	public String getPlatform(){
		return this.platform;
	}

	public void setDeveloper(String developer){
		this.developer = developer;
	}
	
	public String getDeveloper(){
		return this.developer;
	}

	public void setReleaseDate(String releaseDate){
		this.releaseDate = releaseDate;
	}
	
	public String getReleaseDate(){
		return this.releaseDate;
	}

	public void setRating(String rating){
		this.rating = rating;
	}
	
	public String getRating(){
		return this.rating;
	}
}