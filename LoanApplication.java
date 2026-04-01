class LoanApplication {
	private int id;
	private String applicantName;
	private double amount;
	private String loanType;
	private String status;
	private String applyDate;
	private String bankName;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setApplicantName(String applicantName){
		this.applicantName = applicantName;
	}
	
	public String getApplicantName(){
		return this.applicantName;
	}

	public void setAmount(double amount){
		this.amount = amount;
	}
	
	public double getAmount(){
		return this.amount;
	}

	public void setLoanType(String loanType){
		this.loanType = loanType;
	}
	
	public String getLoanType(){
		return this.loanType;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}

	public void setApplyDate(String applyDate){
		this.applyDate = applyDate;
	}
	
	public String getApplyDate(){
		return this.applyDate;
	}

	public void setBankName(String bankName){
		this.bankName = bankName;
	}
	
	public String getBankName(){
		return this.bankName;
	}
}