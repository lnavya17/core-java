class UserAccount{
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private String confirm;
	private long contactNo;
	private String dob;
	private String gender;
	
	public void setFirstName(String firstName){
		this.firstName = firstName;
	}
	
	public String getFirstName(){
		return this.firstName;
	}
	
	public void setLastName(String lastName){
		this.lastName = lastName;
	}
	
	public String getLastName(){
		return this.lastName;
	}
	
	public void setEmail(String email){
		this.email = email;
	}
	
	public String getEmail(){
		return this.email;
	}
	
	public void setPassword(String password){
		this.password = password;
	}
	
	public String getPassword(){
		return this.password;
	}
	
	public void setConfirm(String confirm){
		this.confirm = confirm;
	}
	
	public String getConfirm(){
		return this.confirm;
	}
	
	public void setContactNo(long contactNo){
		this.contactNo = contactNo;
	}
	
	public long getContactNo(){
		return this.contactNo;
	}
	
	public void setDob(String dob){
		this.dob = dob;
	}
	
	public String getDob(){
		return this.dob;
	}
	
	public void setGender(String gender){
		this.gender = gender;
	}
	
	public String getGender(){
		return this.gender;
	}
	
}