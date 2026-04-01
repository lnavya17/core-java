class PhoneSettings {
	private int id;
	private String deviceName;
	private String osVersion;
	private String network;
	private String language;
	private String theme;
	private String security;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setDeviceName(String deviceName){ 
		this.deviceName = deviceName; 
	}
	
	public String getDeviceName(){ 
		return this.deviceName; 
	}

	public void setOsVersion(String osVersion){ 
		this.osVersion = osVersion; 
	}
	
	public String getOsVersion(){ 
		return this.osVersion; 
	}

	public void setNetwork(String network){ 
		this.network = network; 
	}
	
	public String getNetwork(){ 
		return this.network; 
	}

	public void setLanguage(String language){ 
		this.language = language; 
	}
	
	public String getLanguage(){ 
		return this.language; 
	}

	public void setTheme(String theme){ 
		this.theme = theme; 
	}
	
	public String getTheme(){ 
		return this.theme; 
	}

	public void setSecurity(String security){ 
		this.security = security; 
	}
	
	public String getSecurity(){ 
		return this.security; 
	}
}