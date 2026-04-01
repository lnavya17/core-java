class BroadCastDetails {
	private int id;
	private String channelName;
	private String programName;
	private String timing;
	private String host;
	private String category;
	private String status;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setChannelName(String channelName){ 
		this.channelName = channelName; 
	}
	
	public String getChannelName(){ 
		return this.channelName; 
	}

	public void setProgramName(String programName){ 
		this.programName = programName; 
	}
	
	public String getProgramName(){ 
		return this.programName; 
	}

	public void setTiming(String timing){ 
		this.timing = timing; 
	}
	
	public String getTiming(){ 
		return this.timing; 
	}

	public void setHost(String host){ 
		this.host = host; 
	}
	
	public String getHost(){ 
		return this.host; 
	}

	public void setCategory(String category){ 
		this.category = category; 
	}
	
	public String getCategory(){ 
		return this.category; 
	}

	public void setStatus(String status){ 
		this.status = status; 
	}
	
	public String getStatus(){ 
		return this.status; 
	}
}