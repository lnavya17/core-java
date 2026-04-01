class GpsDetails {
	private int id;
	private String locationName;
	private double latitude;
	private double longitude;
	private String device;
	private String date;
	private String status;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setLocationName(String locationName){
		this.locationName = locationName;
	}
	
	public String getLocationName(){
		return this.locationName;
	}

	public void setLatitude(double latitude){
		this.latitude = latitude;
	}
	
	public double getLatitude(){
		return this.latitude;
	}

	public void setLongitude(double longitude){
		this.longitude = longitude;
	}
	
	public double getLongitude(){
		return this.longitude;
	}

	public void setDevice(String device){
		this.device = device;
	}
	
	public String getDevice(){
		return this.device;
	}

	public void setDate(String date){
		this.date = date;
	}
	
	public String getDate(){
		return this.date;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
}