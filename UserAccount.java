class UserAccount{
	private int userID;
	private String userName;
	private long phoneNo;
	private String password;
	private String dob;
	private String gender;
	private String bio;
	
	public void setUserId(int userID){
		this.userID = userID;
	}
	
	public int getUserId(){
		return this.userID;
	}
	
	public void setUserName(String userName){
		this.userName = userName;
	}
	
	public String getUserName(){
		return this.userName;
	}
	
	public void setPhoneNo(long phoneNo){
		this.phoneNo = phoneNo;
	}
	
	public long getPhoneNo(){
		return this.phoneNo;
	}
	
	public void setPassword(String password){
		this.password = password;
	}
	
	public String getPassword(){
		return this.password;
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
	
	public void setBio(String bio){
		this.bio = bio;
	}
	
	public String getBio(){
		return this.bio;
	}
}