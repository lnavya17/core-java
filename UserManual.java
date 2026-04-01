class UserManual {
	private int id;
	private String title;
	private String author;
	private String version;
	private String language;
	private String publishedDate;
	private String description;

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

	public void setAuthor(String author){ 
		this.author = author; 
	}
	
	public String getAuthor(){ 
		return this.author; 
	}

	public void setVersion(String version){ 
		this.version = version; 
	}
	
	public String getVersion(){ 
		return this.version; 
	}

	public void setLanguage(String language){ 
		this.language = language; 
	}
	
	public String getLanguage(){ 
		return this.language; 
	}

	public void setPublishedDate(String publishedDate){ 
		this.publishedDate = publishedDate; 
	}
	
	public String getPublishedDate(){ 
		return this.publishedDate; 
	}

	public void setDescription(String description){ 
		this.description = description; 
	}
	
	public String getDescription(){ 
		return this.description; 
	}
}