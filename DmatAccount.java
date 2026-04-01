class DmatAccount {
	private int id;
	private String holderName;
	private String brokerName;
	private String accountNumber;
	private double balance;
	private String accountType;
	private String status;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setHolderName(String holderName){
		this.holderName = holderName;
	}
	
	public String getHolderName(){
		return this.holderName;
	}

	public void setBrokerName(String brokerName){
		this.brokerName = brokerName;
	}
	
	public String getBrokerName(){
		return this.brokerName;
	}

	public void setAccountNumber(String accountNumber){
		this.accountNumber = accountNumber;
	}
	
	public String getAccountNumber(){
		return this.accountNumber;
	}

	public void setBalance(double balance){
		this.balance = balance;
	}
	
	public double getBalance(){
		return this.balance;
	}

	public void setAccountType(String accountType){
		this.accountType = accountType;
	}
	
	public String getAccountType(){
		return this.accountType;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
}