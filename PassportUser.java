class PassportUser {
	private int userId;
	private String userName;
	private String country;
	private String passportType;
	private String status;
	private String dob;
	private String gender;

	public void setUserId(int userId){
		this.userId = userId;
	}
	
	public int getUserId(){
		return this.userId;
	}

	public void setUserName(String userName){
		this.userName = userName;
	}
	
	public String getUserName(){
		return this.userName; 
	}

	public void setCountry(String country){
		this.country = country;
	}
	
	public String getCountry(){
		return this.country;
	}

	public void setPassportType(String passportType){
		this.passportType = passportType;
	}
	
	public String getPassportType(){
		return this.passportType;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
	
	public void setdob(String dob){
		this.dob = dob;
	}
	
	public String getdob(){
		return this.dob;
	}
	
	public void setGender(String gender){
		this.gender = gender;
	}
	
	public String getGender(){
		return this.gender;
	}
}