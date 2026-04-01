class TicketDetails {
	private int id;
	private String passengerName;
	private String source;
	private String destination;
	private String travelDate;
	private double fare;
	private String status;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setPassengerName(String passengerName){ 
		this.passengerName = passengerName; 
	}
	
	public String getPassengerName(){ 
		return this.passengerName; 
	}

	public void setSource(String source){ 
		this.source = source; 
	}
	
	public String getSource(){ 
		return this.source; 
	}

	public void setDestination(String destination){ 
		this.destination = destination; 
	}
	
	public String getDestination(){ 
		return this.destination; 
	}

	public void setTravelDate(String travelDate){ 
		this.travelDate = travelDate; 
	}
	
	public String getTravelDate(){ 
		return this.travelDate; 
	}

	public void setFare(double fare){ 
		this.fare = fare; 
	}
	
	public double getFare(){ 
		return this.fare; 
	}

	public void setStatus(String status){ 
		this.status = status; 
	}
	
	public String getStatus(){ 
		return this.status; 
	}
}