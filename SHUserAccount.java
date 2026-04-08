class SHUserAccount{
	private String name;
	private String email;
	private String password;
	private String confirm;
	private long contactNo;
	private String address;
	private String city;
	private int pincode;
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return this.name;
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
	
	public void setAddress(String address){
		this.address = address;
	}
	
	public String getAddress(){
		return this.address;
	}
	
	public void setCity(String city){
		this.city = city;
	}
	
	public String getCity(){
		return this.city;
	}
	
	public void setPincode(int pincode){
		this.pincode = pincode;
	}
	
	public int getPincode(){
		return this.pincode;
	}
	
}