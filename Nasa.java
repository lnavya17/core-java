class Nasa {
	private int id;
	private String missionName;
	private String launchDate;
	private String rocket;
	private String destination;
	private String status;
	private String agency;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setMissionName(String missionName){ 
		this.missionName = missionName; 
	}
	
	public String getMissionName(){ 
		return this.missionName; 
	}

	public void setLaunchDate(String launchDate){ 
		this.launchDate = launchDate; 
	}
	
	public String getLaunchDate(){ 
		return this.launchDate; 
	}

	public void setRocket(String rocket){ 
		this.rocket = rocket; 
	}
	
	public String getRocket(){ 
		return this.rocket; 
	}

	public void setDestination(String destination){ 
		this.destination = destination; 
	}
	
	public String getDestination(){ 
		return this.destination; 
	}

	public void setStatus(String status){ 
		this.status = status; 
	}
	
	public String getStatus(){ 
		return this.status; 
	}

	public void setAgency(String agency){ 
		this.agency = agency; 
	}
	
	public String getAgency(){ 
		return this.agency; 
	}
}