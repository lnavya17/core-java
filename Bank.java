class Bank {
	private int id;
	private String name;
	private String branch;
	private String ifsc;
	private String accountType;
	private double balance;
	private String holderName;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setName(String name){ 
		this.name = name; 
	}
	
	public String getName(){ 
		return this.name; 
	}

	public void setBranch(String branch){ 
		this.branch = branch; 
	}
	
	public String getBranch(){ 
		return this.branch; 
	}

	public void setIfsc(String ifsc){ 
		this.ifsc = ifsc; 
	}
	
	public String getIfsc(){ 
		return this.ifsc; 
	}

	public void setAccountType(String accountType){ 
		this.accountType = accountType; 
	}
	
	public String getAccountType(){ 
		return this.accountType; 
	}

	public void setBalance(double balance){ 
		this.balance = balance; 
	}
	
	public double getBalance(){ 
		return this.balance; 
	}

	public void setHolderName(String holderName){ 
		this.holderName = holderName; 
	}
	
	public String getHolderName(){ 
		return this.holderName; 
	}
}