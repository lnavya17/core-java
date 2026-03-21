class Groww {
    int userId;
    String accountStatus; 
    String investmentType; 
    Stock stock;
	
	public Groww(int userId, String accountStatus, String investmentType, Stock stock){
		this.userId = userId;
		this.accountStatus = accountStatus;
		this.investmentType = investmentType;
		this.stock = stock;
	}

    public void getGrowwDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Account Status: " + accountStatus);
        System.out.println("Investment Class: " + investmentType);
        System.out.println("--- Current Holding ---");
        // Delegating to the associated Stock object
        this.stock.getStockDetails();
        System.out.println("================================");
    }
}