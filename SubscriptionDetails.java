class SubscriptionDetails {
	private int id;
	private String userName;
	private String plan;
	private double price;
	private String startDate;
	private String endDate;
	private String status;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setUserName(String userName){ 
		this.userName = userName; 
	}
	
	public String getUserName(){ 
		return this.userName; 
	}

	public void setPlan(String plan){ 
		this.plan = plan; 
	}
	
	public String getPlan(){ 
		return this.plan; 
	}

	public void setPrice(double price){ 
		this.price = price; 
	}
	
	public double getPrice(){ 
		return this.price; 
	}

	public void setStartDate(String startDate){ 
		this.startDate = startDate; 
	}
	
	public String getStartDate(){ 
		return this.startDate; 
	}

	public void setEndDate(String endDate){ 
		this.endDate = endDate; 
	}
	
	public String getEndDate(){ 
		return this.endDate; 
	}

	public void setStatus(String status){ 
		this.status = status; 
	}
	
	public String getStatus(){ 
		return this.status; 
	}
}